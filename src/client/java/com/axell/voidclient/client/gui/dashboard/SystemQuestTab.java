package com.axell.voidclient.client.gui.dashboard;

import com.axell.voidclient.client.ClientStateSnapshot;
import com.axell.voidclient.client.VoidModClient;
import com.axell.voidclient.client.SystemQuestClientController;
import com.axell.voidclient.feature.SystemQuestFeature;
import com.axell.voidclient.client.gui.*;
import com.axell.voidclient.client.gui.dashboard.VoidDashboardScreen.ClickZone;
import com.google.gson.JsonObject;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;

import static com.axell.voidclient.client.gui.dashboard.VoidDashboardScreen.*;

/** Dashboard tab #16: System Quest. */
final class SystemQuestTab extends DashboardTab {
	SystemQuestTab(VoidDashboardScreen dash) {
		super(dash);
	}

	// ==================== TAB 16: HUNTER SYSTEM QUEST ====================
	@Override
	int render(GuiGraphics ctx, ClientStateSnapshot s, int x, int y, int w, int clipTop, int clipBot, int mx, int my) {
		String sysKey = VoidModClient.getKeyLabel(VoidModClient.systemQuestKey, "J");
		String ariseKey = VoidModClient.getKeyLabel(VoidModClient.shadowAriseKey, "Z");
		String skillKey = VoidModClient.getKeyLabel(VoidModClient.hunterSkillKey, "X");
		int rankIdx = SystemQuestFeature.getRankIndex(s.systemLevel);
		String rankCode = SystemQuestFeature.RANK_CODES[rankIdx];
		String rankTitle = SystemQuestFeature.RANK_TITLES[rankIdx];

		int heroH = 60;
		int heroAccent = s.systemMasterEnabled
				? SystemQuestClientController.HOLO_CYAN_NEON
				: SystemQuestClientController.HOLO_TEXT_MUTED;
		SystemQuestClientController.drawHologramCard(ctx, x, y, w, heroH, heroAccent, false);
		int tx = x + 10;
		Component titleLine = s.systemMasterEnabled
				? VoidTypography.ui("[ ! ] SYSTEM · ").append(VoidTypography.mono(rankCode))
						.append(VoidTypography.ui(" · Lv.")).append(VoidTypography.mono(String.valueOf(s.systemLevel)))
				: VoidTypography.ui("[ SYSTEM OFF ]");
		VoidTypography.draw(ctx, this.textRenderer, fitComponent(titleLine, w - 20), tx, y + 8, heroAccent);
		Component line2;
		if (!s.systemMasterEnabled) {
			line2 = VoidTypography.ui("Disabled — Pure Vanilla gameplay.");
		} else if (s.systemAwakened) {
			line2 = VoidTypography.ui(rankTitle + " · ")
					.append(VoidTypography.mono(s.systemCoins + "G"))
					.append(VoidTypography.ui(" · Shadows "))
					.append(VoidTypography.mono(s.shadowArmy.size() + "/" + s.maxShadows))
					.append(VoidTypography.ui(" · "))
					.append(VoidTypography.mono(String.valueOf(s.systemStatPoints)))
					.append(VoidTypography.ui(" SP"));
		} else {
			line2 = VoidTypography.ui("Dormant — Awakens automatically during play.");
		}
		VoidTypography.draw(ctx, this.textRenderer, fitComponent(line2, w - 56), tx, y + 22, SystemQuestClientController.HOLO_TEXT_WHITE);
		Component keyLine = VoidTypography.ui("Keys: [").append(VoidTypography.mono(sysKey))
				.append(VoidTypography.ui("] System  ·  [")).append(VoidTypography.mono(ariseKey))
				.append(VoidTypography.ui("] Arise  ·  [")).append(VoidTypography.mono(skillKey))
				.append(VoidTypography.ui("] Skill"));
		VoidTypography.draw(ctx, this.textRenderer, fitComponent(keyLine, w - 56),
				tx, y + 37, SystemQuestClientController.HOLO_TEXT_MUTED);
		y += heroH + 8;

		CrimsonTheme.drawSectionHeader(ctx, this.textRenderer, x, y, w, "SYSTEM SWITCH");
		y += 18;
		y = drawToggleCard(ctx, x, y, w, "Enable System Quest",
				s.systemMasterEnabled, clipTop, clipBot, mx, my,
				() -> sendAction("system_toggle_master", new JsonObject()));
		y += 4;

		int openH = 24;
		boolean canOpenWindow = s.systemMasterEnabled && s.systemAwakened;
		boolean hovOpen = canOpenWindow && inClip(mx, my, clipTop, clipBot) && inRect(mx, my, x, y, w, openH);
		String openLbl = !s.systemMasterEnabled
				? "[ SYSTEM OFF ]"
				: (s.systemAwakened
						? ("[ ! ] OPEN 3D SYSTEM  [" + sysKey + "]")
						: "[ AWAITING AWAKENING ]");
		SystemQuestClientController.drawHologramButton(ctx, this.textRenderer, x, y, w, openH,
				openLbl, SystemQuestClientController.HOLO_CYAN_NEON, hovOpen, canOpenWindow);
		if (canOpenWindow && inClip(mx, my, clipTop, clipBot)) {
			int fy = Math.max(y, clipTop);
			int fh = Math.min(y + openH, clipBot) - fy;
			if (fh > 0) {
				dash.clickZones.add(new ClickZone(x, fy, w, fh, () -> {
					if (this.client != null) {
						this.client.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.AMETHYST_BLOCK_CHIME, 1.32F));
						this.client.setScreen(new SystemQuestScreen());
					}
				}));
			}
		}
		y += openH + 10;

		if (s.systemMasterEnabled) {
			CrimsonTheme.drawSectionHeader(ctx, this.textRenderer, x, y, w, "OPTIONS");
			y += 18;
			if (s.systemAwakened) {
				y = drawToggleCard(ctx, x, y, w, "Active Buffs & Quests",
						s.systemEnabled, clipTop, clipBot, mx, my,
						() -> sendAction("system_toggle_enabled", new JsonObject()));
			}
			y = drawToggleCard(ctx, x, y, w, "Daily Penalty Trial",
					s.systemPenaltyEnabled, clipTop, clipBot, mx, my,
					() -> sendAction("system_toggle_penalty", new JsonObject()));
			y = drawToggleCard(ctx, x, y, w, "3D Quest Pin",
					s.systemPinHud, clipTop, clipBot, mx, my,
					() -> sendAction("system_toggle_pin_hud", new JsonObject()));
		}

		return y + 6;
	}

	private Component fitComponent(Component component, int maxWidth) {
		if (VoidTypography.width(this.textRenderer, component) <= maxWidth) {
			return component;
		}
		return VoidTypography.ui(VoidTypography.trimToWidth(this.textRenderer, component.getString(), maxWidth));
	}
}
