package com.axell.voidclient.client.gui;

import com.axell.voidclient.VoidMod;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;

/** Shared font assets and metrics for Void-owned UI. Vanilla game text is left untouched. */
public final class VoidTypography {
	public static final Identifier UI_FONT = Identifier.fromNamespaceAndPath(VoidMod.MOD_ID, "ui");
	public static final Identifier MONO_FONT = Identifier.fromNamespaceAndPath(VoidMod.MOD_ID, "mono");

	private static final String ELLIPSIS = "…";

	private VoidTypography() {
	}

	public static MutableComponent ui(String text) {
		return Component.literal(text).withStyle(style -> style.withFont(new FontDescription.Resource(UI_FONT)));
	}

	public static MutableComponent uiBold(String text) {
		return Component.literal(text).withStyle(style -> style.withFont(new FontDescription.Resource(UI_FONT)).withBold(true));
	}

	public static MutableComponent mono(String text) {
		return Component.literal(text).withStyle(style -> style.withFont(new FontDescription.Resource(MONO_FONT)));
	}

	/** Preserve existing inline formatting while inheriting the Void UI face. */
	public static MutableComponent ui(Component text) {
		return text.copy().withStyle(style -> style.withFont(new FontDescription.Resource(UI_FONT)));
	}

	/** Preserve existing inline formatting while inheriting the numeric/keybind face. */
	public static MutableComponent mono(Component text) {
		return text.copy().withStyle(style -> style.withFont(new FontDescription.Resource(MONO_FONT)));
	}

	public static void draw(GuiGraphics graphics, Font fallback, String text, int x, int y, int color) {
		graphics.drawString(fallback, ui(text), x, y, color);
	}

	/** Draw a pre-styled component without replacing its font (useful for mixed UI/mono labels). */
	public static void draw(GuiGraphics graphics, Font fallback, Component text, int x, int y, int color) {
		graphics.drawString(fallback, text, x, y, color);
	}

	/** Draw a preformatted line whose component styles already include the intended font. */
	public static void draw(GuiGraphics graphics, Font fallback, FormattedCharSequence text, int x, int y, int color) {
		graphics.drawString(fallback, text, x, y, color);
	}

	public static void drawBold(GuiGraphics graphics, Font fallback, String text, int x, int y, int color) {
		graphics.drawString(fallback, uiBold(text), x, y, color);
	}

	public static void drawStyled(GuiGraphics graphics, Font fallback, Component text, int x, int y, int color) {
		graphics.drawString(fallback, ui(text), x, y, color);
	}

	public static void drawMono(GuiGraphics graphics, Font fallback, String text, int x, int y, int color) {
		graphics.drawString(fallback, mono(text), x, y, color);
	}

	public static void drawMono(GuiGraphics graphics, Font fallback, Component text, int x, int y, int color) {
		graphics.drawString(fallback, mono(text), x, y, color);
	}

	public static int width(Font fallback, String text) {
		return fallback.width(ui(text));
	}

	public static int boldWidth(Font fallback, String text) {
		return fallback.width(uiBold(text));
	}

	/** Width of a pre-styled component, matching {@link #draw(GuiGraphics, Font, Component, int, int, int)}. */
	public static int width(Font fallback, Component text) {
		return fallback.width(text);
	}

	public static int styledWidth(Font fallback, Component text) {
		return fallback.width(ui(text));
	}

	public static int monoWidth(Font fallback, String text) {
		return fallback.width(mono(text));
	}

	/** Build a compact location label with the place name in Inter and coordinates in JetBrains Mono. */
	public static Component coordinates(Font fallback, String prefix, String coordinates, int maxWidth) {
		if (maxWidth <= 0) {
			return ui("");
		}
		int coordinateReserve = Math.min(maxWidth, Math.min(56, Math.max(18, maxWidth / 2)));
		String visiblePrefix = trimToWidth(fallback, prefix, maxWidth - coordinateReserve);
		int availableForCoordinates = Math.max(0, maxWidth - width(fallback, visiblePrefix));
		String visibleCoordinates = trimMonoToWidth(fallback, coordinates, availableForCoordinates);
		return ui(visiblePrefix).append(mono(visibleCoordinates));
	}

	/** Truncate without splitting a supplementary Unicode character, using the same font as drawing. */
	public static String trimToWidth(Font fallback, String text, int maxWidth) {
		if (text == null || maxWidth <= 0) {
			return "";
		}
		if (width(fallback, text) <= maxWidth) {
			return text;
		}

		int ellipsisWidth = width(fallback, ELLIPSIS);
		if (ellipsisWidth > maxWidth) {
			return "";
		}
		return prefixToWidth(fallback, text, maxWidth - ellipsisWidth) + ELLIPSIS;
	}

	/** Mono-face version for compact values, coordinates, identifiers and key labels. */
	public static String trimMonoToWidth(Font fallback, String text, int maxWidth) {
		if (text == null || maxWidth <= 0) {
			return "";
		}
		if (monoWidth(fallback, text) <= maxWidth) {
			return text;
		}

		int ellipsisWidth = monoWidth(fallback, ELLIPSIS);
		if (ellipsisWidth > maxWidth) {
			return "";
		}
		return prefixMonoToWidth(fallback, text, maxWidth - ellipsisWidth) + ELLIPSIS;
	}

	private static String prefixToWidth(Font fallback, String text, int maxWidth) {
		return prefixToWidth(text, maxWidth, prefix -> width(fallback, prefix));
	}

	private static String prefixMonoToWidth(Font fallback, String text, int maxWidth) {
		return prefixToWidth(text, maxWidth, prefix -> monoWidth(fallback, prefix));
	}

	private static String prefixToWidth(String text, int maxWidth, WidthFunction width) {
		int codePointCount = text.codePointCount(0, text.length());
		int[] boundaries = new int[codePointCount + 1];
		int offset = 0;
		for (int i = 1; i <= codePointCount; i++) {
			offset += Character.charCount(text.codePointAt(offset));
			boundaries[i] = offset;
		}

		int low = 0;
		int high = codePointCount;
		while (low < high) {
			int mid = (low + high + 1) >>> 1;
			if (width.width(text.substring(0, boundaries[mid])) <= maxWidth) {
				low = mid;
			} else {
				high = mid - 1;
			}
		}
		return text.substring(0, boundaries[low]);
	}

	@FunctionalInterface
	private interface WidthFunction {
		int width(String text);
	}
}
