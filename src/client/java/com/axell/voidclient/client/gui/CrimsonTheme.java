package com.axell.voidclient.client.gui;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

public final class CrimsonTheme {
	public record ThemePalette(
			String name,
			int swatchColor,
			int bgWindow,
			int bgHeaderTop,
			int bgHeaderBot,
			int bgSidebar,
			int bgCard,
			int bgCardHover,
			int bgInput,
			int accent,
			int accentBright,
			int accentDark,
			int borderOuter,
			int borderSubtle,
			int borderHover,
			int textPrimary,
			int textSecondary,
			int textMuted
	) {
	}

	public static final ThemePalette[] PALETTES = {
			// Keep surface, type, and border tokens fixed; let the user's accent choice vary.
			new ThemePalette("Ember", 0xFFE16A77,
					0xF20D1014, 0xFF20262D, 0xFF191E24, 0xF214191E,
					0xFF1B2026, 0xFF272E35, 0xFF11161B,
					0xFFB83A4B, 0xFFE16A77, 0xFF702633,
					0xFF49515A, 0xFF303840, 0xFF8A4350,
					0xFFF4F2EC, 0xFFCBD0D3, 0xFF9AA2AA),
			new ThemePalette("Amethyst", 0xFFC28AE8,
					0xF20D1014, 0xFF20262D, 0xFF191E24, 0xF214191E,
					0xFF1B2026, 0xFF272E35, 0xFF11161B,
					0xFF8052A3, 0xFFC28AE8, 0xFF4A315F,
					0xFF49515A, 0xFF303840, 0xFF72518C,
					0xFFF4F2EC, 0xFFCBD0D3, 0xFF9AA2AA),
			new ThemePalette("Jade", 0xFF6BC59A,
					0xF20D1014, 0xFF20262D, 0xFF191E24, 0xF214191E,
					0xFF1B2026, 0xFF272E35, 0xFF11161B,
					0xFF287650, 0xFF6BC59A, 0xFF204A38,
					0xFF49515A, 0xFF303840, 0xFF397A5B,
					0xFFF4F2EC, 0xFFCBD0D3, 0xFF9AA2AA),
			new ThemePalette("Amber", 0xFFE5B35C,
					0xF20D1014, 0xFF20262D, 0xFF191E24, 0xF214191E,
					0xFF1B2026, 0xFF272E35, 0xFF11161B,
					0xFF8A6124, 0xFFE5B35C, 0xFF5C431E,
					0xFF49515A, 0xFF303840, 0xFF8A6A32,
					0xFFF4F2EC, 0xFFCBD0D3, 0xFF9AA2AA),
			new ThemePalette("Glacier", 0xFF72BBD2,
					0xF20D1014, 0xFF20262D, 0xFF191E24, 0xF214191E,
					0xFF1B2026, 0xFF272E35, 0xFF11161B,
					0xFF316E82, 0xFF72BBD2, 0xFF244957,
					0xFF49515A, 0xFF303840, 0xFF39778B,
					0xFFF4F2EC, 0xFFCBD0D3, 0xFF9AA2AA)
	};

	private static int activeThemeIndex = 0;

	// Live Dynamic Palette Tokens (automatically updated when theme changes!)
	public static int BG_WINDOW = PALETTES[0].bgWindow();
	public static int BG_HEADER_TOP = PALETTES[0].bgHeaderTop();
	public static int BG_HEADER_BOT = PALETTES[0].bgHeaderBot();
	public static int BG_SIDEBAR = PALETTES[0].bgSidebar();
	public static int BG_CARD = PALETTES[0].bgCard();
	public static int BG_CARD_HOVER = PALETTES[0].bgCardHover();
	public static int BG_INPUT = PALETTES[0].bgInput();

	public static int CRIMSON = PALETTES[0].accent();
	public static int CRIMSON_BRIGHT = PALETTES[0].accentBright();
	public static int CRIMSON_DARK = PALETTES[0].accentDark();
	public static int BORDER_OUTER = PALETTES[0].borderOuter();
	public static int BORDER_SUBTLE = PALETTES[0].borderSubtle();
	public static int BORDER_HOVER = PALETTES[0].borderHover();

	public static int TEXT_PRIMARY = PALETTES[0].textPrimary();
	public static int TEXT_SECONDARY = PALETTES[0].textSecondary();
	public static int TEXT_MUTED = PALETTES[0].textMuted();

	// Semantic status colors (consistent across themes)
	public static final int EMERALD = 0xFF23D17B;
	public static final int GOLD = 0xFFFFBC3B;
	public static final int AMETHYST = 0xFFD86BFF;
	public static final int CYAN = 0xFF38C9FF;

	// Smooth 60-240 FPS micro-animation state for toggles & sliders
	private static final Map<Integer, Float> SWITCH_PROGRESS = new HashMap<>();
	private static final Map<Integer, Long> SWITCH_TIME_NS = new HashMap<>();

	private CrimsonTheme() {
	}

	public static int getActiveThemeIndex() {
		return activeThemeIndex;
	}

	public static ThemePalette getActivePalette() {
		return PALETTES[activeThemeIndex];
	}

	public static void applyTheme(int index) {
		int idx = Math.max(0, Math.min(PALETTES.length - 1, index));
		activeThemeIndex = idx;
		ThemePalette p = PALETTES[idx];
		BG_WINDOW = p.bgWindow();
		BG_HEADER_TOP = p.bgHeaderTop();
		BG_HEADER_BOT = p.bgHeaderBot();
		BG_SIDEBAR = p.bgSidebar();
		BG_CARD = p.bgCard();
		BG_CARD_HOVER = p.bgCardHover();
		BG_INPUT = p.bgInput();
		CRIMSON = p.accent();
		CRIMSON_BRIGHT = p.accentBright();
		CRIMSON_DARK = p.accentDark();
		BORDER_OUTER = p.borderOuter();
		BORDER_SUBTLE = p.borderSubtle();
		BORDER_HOVER = p.borderHover();
		TEXT_PRIMARY = p.textPrimary();
		TEXT_SECONDARY = p.textSecondary();
		TEXT_MUTED = p.textMuted();
	}

	// ==================== VOID FIELD KIT TOKENS & VECTOR WIDGETS ====================

	public static void drawPanel(GuiGraphics ctx, int x, int y, int w, int h) {
		// Solid, crisp frame: the world remains visible around it without glass blur or glow.
		drawRoundedRect(ctx, x, y, w, h, 2.0F, BG_WINDOW);
		drawRoundedOutline(ctx, x, y, w, h, 2.0F, 1.0F, BORDER_OUTER);
	}

	public static void drawCard(GuiGraphics ctx, int x, int y, int w, int h, boolean hovered, int accentBarColor) {
		float r = 2.0F;
		drawRoundedRect(ctx, x, y, w, h, r, hovered ? BG_CARD_HOVER : BG_CARD);
		drawRoundedOutline(ctx, x, y, w, h, r, 1.0F, hovered ? BORDER_HOVER : BORDER_SUBTLE);
		if (accentBarColor != 0) {
			drawRoundedRect(ctx, x + 1, y + 4, 2.0F, Math.max(4, h - 8), 0.0F, accentBarColor);
		}
	}

	public static void drawSectionHeader(GuiGraphics ctx, Font font, int x, int y, int w, String title) {
		drawRoundedRect(ctx, x, y + 3, 2.0F, 9.0F, 0.0F, CRIMSON_BRIGHT);
		VoidTypography.drawBold(ctx, font, title, x + 7, y + 4, TEXT_PRIMARY);
		int textW = VoidTypography.boldWidth(font, title);
		if (x + textW + 14 < x + w) {
			ctx.fill(x + textW + 12, y + 8, x + w, y + 9, BORDER_SUBTLE);
		}
	}

	public static void drawPillSwitch(GuiGraphics ctx, int x, int y, boolean on, boolean hovered) {
		int w = 30;
		int h = 14;
		float r = h * 0.5F;

		// Smooth frame-independent spring animation keyed by widget screen slot
		int animKey = (x * 7349) ^ (y * 3187);
		long now = System.nanoTime();
		float target = on ? 1.0F : 0.0F;
		float cur = SWITCH_PROGRESS.getOrDefault(animKey, target);
		long prevNs = SWITCH_TIME_NS.getOrDefault(animKey, now);
		float dt = Math.min(0.05F, Math.max(0.0F, (now - prevNs) / 1_000_000_000.0F));
		if (Math.abs(target - cur) > 0.003F) {
			cur += (target - cur) * (1.0F - (float) Math.exp(-dt * 18.0F));
		} else {
			cur = target;
		}
		SWITCH_PROGRESS.put(animKey, cur);
		SWITCH_TIME_NS.put(animKey, now);
		if (SWITCH_PROGRESS.size() > 256) {
			SWITCH_PROGRESS.clear();
			SWITCH_TIME_NS.clear();
		}

		int offTrack = hovered ? brighten(BG_CARD_HOVER, 12) : darken(BG_CARD, 8);
		int onTrack = hovered ? CRIMSON_BRIGHT : CRIMSON;
		int trackColor = lerpColor(offTrack, onTrack, cur);
		int borderColor = lerpColor(BORDER_SUBTLE, brighten(CRIMSON_BRIGHT, 28), cur);

		if (cur > 0.15F) {
			drawRoundedRect(ctx, x - 0.8F, y - 0.8F, w + 1.6F, h + 1.6F, r + 0.8F, withAlpha(CRIMSON_BRIGHT, (int) (36 * cur)));
		}
		drawRoundedRect(ctx, x, y, w, h, r, trackColor);
		drawRoundedOutline(ctx, x, y, w, h, r, 0.55F, borderColor);

		float knobR = 4.8F;
		float knobCx = (x + 7.0F) + cur * (w - 14.0F);
		float knobCy = y + h * 0.5F;
		drawCircle(ctx, knobCx, knobCy + 0.6F, knobR, 0x44000000);
		drawCircle(ctx, knobCx, knobCy, knobR, lerpColor(0xFFC5B8C0, 0xFFFFFFFF, cur));
	}

	public static void drawButton(GuiGraphics ctx, Font font, int x, int y, int w, int h, String label, int accentColor, boolean hovered) {
		drawButton(ctx, font, x, y, w, h, VoidTypography.ui(label), accentColor, hovered);
	}

	public static void drawButton(GuiGraphics ctx, Font font, int x, int y, int w, int h,
			 net.minecraft.network.chat.Component label, int accentColor, boolean hovered) {
		float r = 2.0F;
		int fill = hovered ? brighten(accentColor, 12) : accentColor;
		drawRoundedRect(ctx, x, y, w, h, r, fill);
		drawRoundedOutline(ctx, x, y, w, h, r, 1.0F, hovered ? TEXT_PRIMARY : darken(fill, 22));
		int tx = x + (w - VoidTypography.width(font, label)) / 2;
		int ty = y + (h - 8) / 2;
		VoidTypography.draw(ctx, font, label, tx, ty, contrastText(fill));
	}

	public static void drawSubtleButton(GuiGraphics ctx, Font font, int x, int y, int w, int h, String label, boolean active, boolean hovered) {
		drawSubtleButton(ctx, font, x, y, w, h, VoidTypography.ui(label), active, hovered);
	}

	public static void drawSubtleButton(GuiGraphics ctx, Font font, int x, int y, int w, int h,
			 net.minecraft.network.chat.Component label, boolean active, boolean hovered) {
		float r = 2.0F;
		int fill = active ? CRIMSON_DARK : (hovered ? BG_CARD_HOVER : BG_CARD);
		int border = active ? CRIMSON_BRIGHT : (hovered ? BORDER_HOVER : BORDER_SUBTLE);
		drawRoundedRect(ctx, x, y, w, h, r, fill);
		drawRoundedOutline(ctx, x, y, w, h, r, active || hovered ? 1.0F : 0.65F, border);
		int tx = x + (w - VoidTypography.width(font, label)) / 2;
		int ty = y + (h - 8) / 2;
		VoidTypography.draw(ctx, font, label, tx, ty, active || hovered ? TEXT_PRIMARY : TEXT_SECONDARY);
	}

	public static void drawSlider(GuiGraphics ctx, Font font, int x, int y, int w, String label, String badge, int value, int min, int max, boolean active) {
		VoidTypography.draw(ctx, font, label, x, y, TEXT_PRIMARY);
		int bw = VoidTypography.monoWidth(font, badge) + 10;
		drawBadge(ctx, font, x + w - bw, y - 1, VoidTypography.mono(badge),
				active ? withAlpha(CRIMSON, 75) : BG_INPUT,
				active ? CRIMSON_BRIGHT : BORDER_SUBTLE,
				active ? GOLD : TEXT_SECONDARY);

		float trackY = y + 13.5F;
		float trackH = 5.0F;
		float tr = 2.5F;
		drawRoundedRect(ctx, x, trackY, w, trackH, tr, BG_INPUT);
		drawRoundedOutline(ctx, x, trackY, w, trackH, tr, 0.5F, BORDER_SUBTLE);

		float ratio = (max <= min) ? 1.0F : Math.max(0.0F, Math.min(1.0F, (float) (value - min) / (float) (max - min)));
		float fillW = Math.max(0.0F, w * ratio);
		if (fillW > 1.5F) {
			drawRoundedGradient(ctx, x, trackY, fillW, trackH, Math.min(tr, fillW * 0.5F), CRIMSON_BRIGHT, CRIMSON);
		}

		float knobCx = x + Math.max(4.0F, Math.min(w - 4.0F, w * ratio));
		float knobCy = trackY + trackH * 0.5F;
		if (active) {
			drawCircle(ctx, knobCx, knobCy, 6.0F, withAlpha(CRIMSON_BRIGHT, 65));
		}
		drawCircle(ctx, knobCx, knobCy, 4.2F, active ? 0xFFFFFFFF : 0xFFF2ECF0);
		drawCircle(ctx, knobCx, knobCy, 2.0F, CRIMSON_BRIGHT);
	}

	public static int drawBadge(GuiGraphics ctx, Font font, int x, int y, String text, int bg, int border, int textColor) {
		return drawBadge(ctx, font, x, y, VoidTypography.ui(text), bg, border, textColor);
	}

	public static int drawBadge(GuiGraphics ctx, Font font, int x, int y, net.minecraft.network.chat.Component text,
			int bg, int border, int textColor) {
		int w = VoidTypography.width(font, text) + 10;
		int h = 11;
		float r = 1.5F;
		drawRoundedRect(ctx, x, y, w, h, r, bg);
		drawRoundedOutline(ctx, x, y, w, h, r, 0.75F, withAlpha(border, 220));
		VoidTypography.draw(ctx, font, text, x + 5, y + 2, textColor);
		return w;
	}

	// ==================== LOW-LEVEL GPU-BATCHED ROUNDED VECTOR PRIMITIVES ====================

	public static void drawRoundedRect(GuiGraphics ctx, float x, float y, float w, float h, float radius, int color) {
		drawRoundedGradient(ctx, x, y, w, h, radius, color, color);
	}

	public static void drawRoundedGradient(GuiGraphics ctx, float x, float y, float w, float h, float radius, int topColor, int botColor) {
		if (w <= 0.2F || h <= 0.2F) return;
		if (((topColor >>> 24) & 0xFF) == 0 && ((botColor >>> 24) & 0xFF) == 0) return;

		float r = Math.max(0.0F, Math.min(Math.min(radius, 2.0F), Math.min(w, h) * 0.5F));
		int arcSteps = 5;
		int totalPts = (arcSteps + 1) * 4; // 24 points (even -> pairs cleanly into 12 QUADS!)
		float[] px = new float[totalPts];
		float[] py = new float[totalPts];
		int[] pc = new int[totalPts];

		float[][] centers = {
				{x + w - r, y + r},
				{x + w - r, y + h - r},
				{x + r, y + h - r},
				{x + r, y + r}
		};
		double[] startAngles = {-Math.PI * 0.5D, 0.0D, Math.PI * 0.5D, Math.PI};

		int idx = 0;
		for (int q = 0; q < 4; q++) {
			for (int i = 0; i <= arcSteps; i++) {
				double ang = startAngles[q] + (i * (Math.PI * 0.5D) / arcSteps);
				float vx = centers[q][0] + (float) (Math.cos(ang) * r);
				float vy = centers[q][1] + (float) (Math.sin(ang) * r);
				float t = Math.max(0.0F, Math.min(1.0F, (vy - y) / Math.max(1.0F, h)));
				px[idx] = vx;
				py[idx] = vy;
				pc[idx] = (topColor == botColor) ? topColor : lerpColor(topColor, botColor, t);
				idx++;
			}
		}

		float cx = x + w * 0.5F;
		float cy = y + h * 0.5F;
		int centerCol = lerpColor(topColor, botColor, 0.5F);
		GuiVectorRenderer.submitQuads(ctx, false, x - 0.5F, y - 0.5F, x + w + 0.5F, y + h + 0.5F, (vc, pose) -> {
			for (int i = 0; i < totalPts; i += 2) {
				int i1 = (i + 1) % totalPts;
				int i2 = (i + 2) % totalPts;
				GuiVectorRenderer.putQuad(vc, pose,
						cx, cy, centerCol,
						px[i], py[i], pc[i],
						px[i1], py[i1], pc[i1],
						px[i2], py[i2], pc[i2]);
			}
		});
	}

	public static void drawRoundedOutline(GuiGraphics ctx, float x, float y, float w, float h, float radius, float thickness, int color) {
		int alpha = (color >>> 24) & 0xFF;
		if (w <= 0.5F || h <= 0.5F || alpha == 0) return;

		float rOut = Math.max(0.0F, Math.min(Math.min(radius, 2.0F), Math.min(w, h) * 0.5F));
		float rIn = Math.max(0.0F, rOut - thickness);
		int arcSteps = 5;
		int totalPts = (arcSteps + 1) * 4;
		float[] oxArr = new float[totalPts];
		float[] oyArr = new float[totalPts];
		float[] ixArr = new float[totalPts];
		float[] iyArr = new float[totalPts];

		float[][] outCenters = {
				{x + w - rOut, y + rOut},
				{x + w - rOut, y + h - rOut},
				{x + rOut, y + h - rOut},
				{x + rOut, y + rOut}
		};
		float[][] inCenters = {
				{x + w - thickness - rIn, y + thickness + rIn},
				{x + w - thickness - rIn, y + h - thickness - rIn},
				{x + thickness + rIn, y + h - thickness - rIn},
				{x + thickness + rIn, y + thickness + rIn}
		};
		double[] startAngles = {-Math.PI * 0.5D, 0.0D, Math.PI * 0.5D, Math.PI};

		int idx = 0;
		for (int q = 0; q < 4; q++) {
			for (int i = 0; i <= arcSteps; i++) {
				double ang = startAngles[q] + (i * (Math.PI * 0.5D) / arcSteps);
				float cos = (float) Math.cos(ang);
				float sin = (float) Math.sin(ang);
				oxArr[idx] = outCenters[q][0] + cos * rOut;
				oyArr[idx] = outCenters[q][1] + sin * rOut;
				ixArr[idx] = inCenters[q][0] + cos * rIn;
				iyArr[idx] = inCenters[q][1] + sin * rIn;
				idx++;
			}
		}

		GuiVectorRenderer.submitQuads(ctx, false, x - 1.0F, y - 1.0F, x + w + 1.0F, y + h + 1.0F, (vc, pose) -> {
			for (int i = 0; i < totalPts; i++) {
				int next = (i + 1) % totalPts;
				GuiVectorRenderer.putQuad(vc, pose,
						ixArr[i], iyArr[i], color,
						oxArr[i], oyArr[i], color,
						oxArr[next], oyArr[next], color,
						ixArr[next], iyArr[next], color);
			}
		});
	}

	public static void drawCircle(GuiGraphics ctx, float cx, float cy, float radius, int color) {
		int alpha = (color >>> 24) & 0xFF;
		if (radius <= 0.2F || alpha == 0) return;
		GuiVectorRenderer.drawRadialDisc(ctx, false, cx, cy, radius, 24, color, color);
	}

	private static int contrastText(int color) {
		float r = linearChannel((color >>> 16) & 0xFF);
		float g = linearChannel((color >>> 8) & 0xFF);
		float b = linearChannel(color & 0xFF);
		float luminance = 0.2126F * r + 0.7152F * g + 0.0722F * b;
		// The crossover is where black and white provide equal contrast (about 0.179).
		return luminance > 0.179F ? 0xFF101316 : TEXT_PRIMARY;
	}

	private static float linearChannel(int channel) {
		float value = channel / 255.0F;
		return value <= 0.04045F ? value / 12.92F : (float) Math.pow((value + 0.055F) / 1.055F, 2.4F);
	}

	public static int withAlpha(int rgbOrArgb, int alpha) {
		int clamped = Math.max(0, Math.min(255, alpha));
		return (clamped << 24) | (rgbOrArgb & 0x00FFFFFF);
	}

	public static int lerpColor(int c1, int c2, float t) {
		float f = Math.max(0.0F, Math.min(1.0F, t));
		int a1 = (c1 >>> 24) & 0xFF, r1 = (c1 >>> 16) & 0xFF, g1 = (c1 >>> 8) & 0xFF, b1 = c1 & 0xFF;
		int a2 = (c2 >>> 24) & 0xFF, r2 = (c2 >>> 16) & 0xFF, g2 = (c2 >>> 8) & 0xFF, b2 = c2 & 0xFF;
		int a = Math.round(a1 + (a2 - a1) * f);
		int r = Math.round(r1 + (r2 - r1) * f);
		int g = Math.round(g1 + (g2 - g1) * f);
		int b = Math.round(b1 + (b2 - b1) * f);
		return (a << 24) | (r << 16) | (g << 8) | b;
	}

	public static int brighten(int argb, int delta) {
		int a = (argb >>> 24) & 0xFF;
		int r = Math.min(255, ((argb >>> 16) & 0xFF) + delta);
		int g = Math.min(255, ((argb >>> 8) & 0xFF) + delta);
		int b = Math.min(255, (argb & 0xFF) + delta);
		return (a << 24) | (r << 16) | (g << 8) | b;
	}

	public static int darken(int argb, int delta) {
		int a = (argb >>> 24) & 0xFF;
		int r = Math.max(0, ((argb >>> 16) & 0xFF) - delta);
		int g = Math.max(0, ((argb >>> 8) & 0xFF) - delta);
		int b = Math.max(0, (argb & 0xFF) - delta);
		return (a << 24) | (r << 16) | (g << 8) | b;
	}
}
