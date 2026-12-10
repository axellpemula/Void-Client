package com.axell.voidclient.client.gui;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * EditBox input behavior with a custom-font renderer so the caret, selection and text metrics
 * stay in sync with VoidTypography instead of the vanilla face.
 */
public final class VoidTextInput extends EditBox {
	private final Font uiFont;
	private Component uiHint = Component.empty();
	private int uiTextColor = 0xFFF1F4F8;
	private int displayStart;
	private boolean monospace;
	private String lastLayoutValue;
	private int lastLayoutCursor = -1;
	private int lastLayoutWidth = -1;
	private boolean lastLayoutMonospace;
	private int selectionPosition;
	private boolean editable = true;

	public VoidTextInput(Font font, int x, int y, int width, int height, Component message) {
		super(font, x, y, width, height, message);
		this.uiFont = font;
	}

	public void setUiHint(Component hint) {
		this.uiHint = hint == null ? Component.empty() : hint;
		super.setHint(this.uiHint);
	}

	public void setUiTextColor(int color) {
		this.uiTextColor = color;
		super.setTextColor(color);
	}

	@Override
	public void setHighlightPos(int position) {
		super.setHighlightPos(position);
		this.selectionPosition = clampPosition(this.getValue(), position);
	}

	@Override
	public void setEditable(boolean editable) {
		super.setEditable(editable);
		this.editable = editable;
	}

	public void setMonospace(boolean monospace) {
		if (this.monospace != monospace) {
			this.monospace = monospace;
			this.displayStart = 0;
			this.lastLayoutValue = null;
		}
	}

	/** Draw this field after its parent draws the input surface and focus outline. */
	public void renderCustom(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		if (!this.isVisible()) {
			return;
		}

		int textX = this.getX() + 1;
		int textY = this.getY() + Math.max(0, (this.getHeight() - 8) / 2);
		int availableWidth = Math.max(0, this.getWidth() - 2);
		String value = this.getValue();
		int cursor = clampPosition(value, this.getCursorPosition());
		int selection = clampPosition(value, this.selectionPosition);
		this.updateDisplayStart(value, cursor, availableWidth);

		if (availableWidth <= 0) {
			return;
		}

		int visibleEnd = this.findVisibleEnd(value, this.displayStart, availableWidth);
		String visible = value.substring(this.displayStart, visibleEnd);
		int color = this.editable ? this.uiTextColor : 0xFF8994A3;

		graphics.enableScissor(textX, textY - 1, textX + availableWidth, textY + 9);
		try {
			if (value.isEmpty() && !this.uiHint.getString().isEmpty()) {
				this.drawHint(graphics, textX, textY, color);
			} else {
				int selectionStart = Math.min(cursor, selection);
				int selectionEnd = Math.max(cursor, selection);
				int clippedStart = Math.max(selectionStart, this.displayStart);
				int clippedEnd = Math.min(selectionEnd, visibleEnd);
				if (clippedEnd > clippedStart) {
					int sx1 = textX + this.textWidth(value.substring(this.displayStart, clippedStart));
					int sx2 = textX + this.textWidth(value.substring(this.displayStart, clippedEnd));
					graphics.fill(sx1, textY - 1, sx2, textY + 9,
							CrimsonTheme.withAlpha(CrimsonTheme.CRIMSON_BRIGHT, 120));
				}

				this.drawText(graphics, visible, textX, textY, color);

				if (this.isFocused() && this.editable && selectionStart == selectionEnd
						&& (System.currentTimeMillis() / 500L) % 2L == 0L) {
					int caretX = textX + this.textWidth(
							value.substring(this.displayStart, Math.max(this.displayStart, cursor)));
					graphics.fill(caretX, textY - 1, caretX + 1, textY + 9, CrimsonTheme.CRIMSON_BRIGHT);
				}
			}
		} finally {
			graphics.disableScissor();
		}
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
		boolean handled = super.mouseClicked(event, doubled);
		if (handled && event.button() == 0 && this.isFocused()) {
			int clicked = this.cursorAt(event.x());
			if (doubled) {
				String value = this.getValue();
				this.setHighlightPos(wordStart(value, clicked));
				this.setCursorPosition(wordEnd(value, clicked));
			} else {
				this.setCursorPosition(clicked);
				if (!event.hasShiftDown()) {
					this.setHighlightPos(clicked);
				}
			}
		}
		return handled;
	}

	@Override
	public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
		boolean handled = super.mouseDragged(event, deltaX, deltaY);
		if (handled && event.button() == 0 && this.isFocused()) {
			this.setCursorPosition(this.cursorAt(event.x()));
		}
		return handled;
	}

	private void drawHint(GuiGraphics graphics, int x, int y, int color) {
		if (this.monospace) {
			VoidTypography.drawMono(graphics, this.uiFont, this.uiHint, x, y, color);
		} else {
			VoidTypography.drawStyled(graphics, this.uiFont, this.uiHint, x, y, color);
		}
	}

	private void drawText(GuiGraphics graphics, String text, int x, int y, int color) {
		if (this.monospace) {
			VoidTypography.drawMono(graphics, this.uiFont, text, x, y, color);
		} else {
			VoidTypography.draw(graphics, this.uiFont, text, x, y, color);
		}
	}

	private int textWidth(String text) {
		return this.monospace
				? VoidTypography.monoWidth(this.uiFont, text)
				: VoidTypography.width(this.uiFont, text);
	}

	private void updateDisplayStart(String value, int cursor, int availableWidth) {
		if (value.equals(this.lastLayoutValue) && cursor == this.lastLayoutCursor
				&& availableWidth == this.lastLayoutWidth && this.monospace == this.lastLayoutMonospace) {
			return;
		}

		if (cursor <= 0 || availableWidth <= 0
				|| this.textWidth(value.substring(0, cursor)) <= availableWidth) {
			this.displayStart = 0;
			this.rememberLayout(value, cursor, availableWidth);
			return;
		}

		// Find the earliest code-point boundary whose suffix still fits. A binary search avoids
		// repeatedly measuring thousands of characters in long ID-list settings.
		int low = 0; // known too wide
		int high = cursor; // empty suffix always fits
		while (low < high) {
			int mid = (low + high) >>> 1;
			if (mid > low && mid < high
					&& Character.isLowSurrogate(value.charAt(mid))
					&& Character.isHighSurrogate(value.charAt(mid - 1))) {
				mid--;
			}
			if (mid <= low) {
				mid = low + Character.charCount(value.codePointAt(low));
			}
			if (mid >= high) {
				break;
			}
			if (this.textWidth(value.substring(mid, cursor)) <= availableWidth) {
				high = mid;
			} else {
				low = mid;
			}
		}
		this.displayStart = high;
		this.rememberLayout(value, cursor, availableWidth);
	}

	private void rememberLayout(String value, int cursor, int availableWidth) {
		this.lastLayoutValue = value;
		this.lastLayoutCursor = cursor;
		this.lastLayoutWidth = availableWidth;
		this.lastLayoutMonospace = this.monospace;
	}

	private int findVisibleEnd(String value, int start, int availableWidth) {
		int end = start;
		while (end < value.length()) {
			int next = end + Character.charCount(value.codePointAt(end));
			if (this.textWidth(value.substring(start, next)) > availableWidth) {
				break;
			}
			end = next;
		}
		return end;
	}

	private int cursorAt(double mouseX) {
		String value = this.getValue();
		int start = clampPosition(value, this.displayStart);
		int end = this.findVisibleEnd(value, start, Math.max(0, this.getWidth() - 2));
		int localX = (int) Math.round(mouseX - (this.getX() + 1));
		int index = start;
		while (index < end) {
			int next = index + Character.charCount(value.codePointAt(index));
			int left = this.textWidth(value.substring(start, index));
			int right = this.textWidth(value.substring(start, next));
			if (localX < (left + right) / 2.0) {
				return index;
			}
			index = next;
		}
		return end;
	}

	private static int wordStart(String value, int position) {
		int start = clampPosition(value, position);
		while (start > 0 && value.charAt(start - 1) == ' ') {
			start--;
		}
		while (start > 0 && value.charAt(start - 1) != ' ') {
			start--;
		}
		return start;
	}

	private static int wordEnd(String value, int position) {
		int end = clampPosition(value, position);
		while (end < value.length() && value.charAt(end) == ' ') {
			end++;
		}
		while (end < value.length() && value.charAt(end) != ' ') {
			end++;
		}
		return end;
	}

	private static int clampPosition(String value, int index) {
		int clamped = Math.max(0, Math.min(value.length(), index));
		if (clamped > 0 && clamped < value.length()
				&& Character.isLowSurrogate(value.charAt(clamped))
				&& Character.isHighSurrogate(value.charAt(clamped - 1))) {
			return clamped - 1;
		}
		return clamped;
	}
}
