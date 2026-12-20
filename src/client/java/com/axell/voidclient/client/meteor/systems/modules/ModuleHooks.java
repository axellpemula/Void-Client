/*
 * Void Client - Copyright (C) 2026 xVoid Axell. GPL-3.0-or-later.
 */

package com.axell.voidclient.client.meteor.systems.modules;

import org.jetbrains.annotations.Nullable;


/**
 * Null-safe module lookups for mixins. Render code can run before the module system exists
 * (other mods call into vanilla early), so mixins go through here instead of {@code Modules.get().get(...)}.
 */
public final class ModuleHooks {
	private ModuleHooks() {
	}

	public static <T extends Module> @Nullable T get(Class<T> klass) {
		Modules modules = Modules.get();
		return modules == null ? null : modules.get(klass);
	}

	public static boolean isActive(Class<? extends Module> klass) {
		Module module = get(klass);
		return module != null && module.isActive();
	}


}
