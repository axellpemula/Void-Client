// Void Client - Copyright (C) 2026 xVoid Axell. GPL-3.0-or-later.
package com.axell.voidclient.client.compat;

import net.fabricmc.loader.api.FabricLoader;

/** Optional mods detected at runtime (Sodium and Baritone). */
public final class OptionalMods {
	public static final boolean SODIUM = FabricLoader.getInstance().isModLoaded("sodium");
	/** Baritone (Meteor's fork, mod id "baritone"): Excavator, pathing commands, click-to-path, #come with Freecam. */
	public static final boolean BARITONE = FabricLoader.getInstance().isModLoaded("baritone");

	private OptionalMods() {
	}
}
