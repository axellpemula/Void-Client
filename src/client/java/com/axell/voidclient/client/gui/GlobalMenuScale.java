package com.axell.voidclient.client.gui;

import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.axell.voidclient.VoidMod;
import com.axell.voidclient.client.compat.GuiCompat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.MouseButtonEvent;

/** One client-wide scale shared by the dashboard, backpack, builder studio and blueprint scanner. */
public final class GlobalMenuScale {
	public static final int MIN_PERCENT = 75;
	public static final int MAX_PERCENT = 125;
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir()
			.resolve("void_client").resolve("menu_scale.json");

	private static float scale = 1.0F;
	private static boolean loaded;

	private GlobalMenuScale() {
	}

	public static int percent() {
		return Math.round(get() * 100.0F);
	}

	public static float get() {
		load();
		return scale;
	}

	/** Live slider preview. Persistence happens once the slider is released. */
	public static void previewPercent(int percent) {
		load();
		scale = clamp(percent) / 100.0F;
	}

	public static void setPercent(int percent) {
		previewPercent(percent);
		save();
	}

	/** Scale around the screen centre, reduced only when needed to keep the panel inside the viewport. */
	public static float fit(int width, int height, int contentWidth, int contentHeight) {
		float requested = get();
		float fitX = Math.max(0.1F, (width - 8.0F) / Math.max(1.0F, contentWidth));
		float fitY = Math.max(0.1F, (height - 8.0F) / Math.max(1.0F, contentHeight));
		return Math.min(requested, Math.min(fitX, fitY));
	}

	public static void push(GuiGraphics ctx, int width, int height, float effectiveScale) {
		GuiCompat.push(ctx);
		GuiCompat.translate(ctx, width * (1.0F - effectiveScale) * 0.5F,
				height * (1.0F - effectiveScale) * 0.5F);
		GuiCompat.scale(ctx, effectiveScale, effectiveScale);
	}

	public static void pop(GuiGraphics ctx) {
		GuiCompat.pop(ctx);
	}

	public static double toMenuX(double screenX, int width, float effectiveScale) {
		return (screenX - width * 0.5) / effectiveScale + width * 0.5;
	}

	public static double toMenuY(double screenY, int height, float effectiveScale) {
		return (screenY - height * 0.5) / effectiveScale + height * 0.5;
	}

	/** Forward-transform a menu-space X coordinate for renderers that bypass the GUI pose stack. */
	public static double toScreenX(double menuX, int width, float effectiveScale) {
		return width * 0.5 + (menuX - width * 0.5) * effectiveScale;
	}

	/** Forward-transform a menu-space Y coordinate for renderers that bypass the GUI pose stack. */
	public static double toScreenY(double menuY, int height, float effectiveScale) {
		return height * 0.5 + (menuY - height * 0.5) * effectiveScale;
	}

	public static MouseButtonEvent toMenuEvent(MouseButtonEvent event, int width, int height, float effectiveScale) {
		return new MouseButtonEvent(
				toMenuX(event.x(), width, effectiveScale),
				toMenuY(event.y(), height, effectiveScale),
				event.buttonInfo());
	}

	public static double toMenuDelta(double delta, float effectiveScale) {
		return delta / effectiveScale;
	}

	private static int clamp(int value) {
		return Math.max(MIN_PERCENT, Math.min(MAX_PERCENT, value));
	}

	private static void load() {
		if (loaded) return;
		loaded = true;
		if (!Files.isRegularFile(FILE)) return;
		try (Reader reader = Files.newBufferedReader(FILE, StandardCharsets.UTF_8)) {
			JsonObject json = GSON.fromJson(reader, JsonObject.class);
			if (json != null && json.has("scale")) {
				float loadedScale = json.get("scale").getAsFloat();
				if (Float.isFinite(loadedScale)) {
					scale = clamp(Math.round(loadedScale * 100.0F)) / 100.0F;
				}
			}
		} catch (Exception e) {
			VoidMod.LOGGER.warn("Could not read global menu scale from {}", FILE, e);
		}
	}

	private static void save() {
		JsonObject json = new JsonObject();
		json.addProperty("scale", scale);
		try {
			Files.createDirectories(FILE.getParent());
			try (Writer writer = Files.newBufferedWriter(FILE, StandardCharsets.UTF_8)) {
				GSON.toJson(json, writer);
			}
		} catch (Exception e) {
			VoidMod.LOGGER.warn("Could not write global menu scale to {}", FILE, e);
		}
	}
}
