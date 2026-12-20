/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Modified for Void Client by xVoid Axell, 2026 (GPL-3.0 section 5a).
 * Original: https://github.com/MeteorDevelopment/meteor-client/blob/efb676db75/src/main/java/meteordevelopment/meteorclient/mixin/DisconnectedScreenMixin.java
 * Also derived from RenderSystemMixin.java in the same revision.
 * Static helpers for the Misc mixins (code called from mixins lives outside the mixin package).
 */

package com.axell.voidclient.client.meteor.systems.modules.misc;

import com.axell.voidclient.client.meteor.VoidCore;
import com.axell.voidclient.client.meteor.systems.modules.ModuleHooks;
import com.axell.voidclient.client.mixin.MinecraftInvoker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;


public final class MiscHooks {
    private MiscHooks() {}

    // Auto Reconnect (DisconnectedScreen)

    public static double reconnectDelayTicks() {
        AutoReconnect autoReconnect = ModuleHooks.get(AutoReconnect.class);
        return autoReconnect == null ? 0 : autoReconnect.time.get() * 20;
    }

    public static boolean showReconnectButtons() {
        AutoReconnect autoReconnect = ModuleHooks.get(AutoReconnect.class);
        return autoReconnect != null && autoReconnect.lastServerConnection != null && !autoReconnect.button.get();
    }

    public static boolean autoReconnectActive() {
        return ModuleHooks.isActive(AutoReconnect.class);
    }

    public static boolean autoReconnectReady() {
        AutoReconnect autoReconnect = ModuleHooks.get(AutoReconnect.class);
        return autoReconnect != null && autoReconnect.isActive() && autoReconnect.lastServerConnection != null;
    }

    public static void toggleAutoReconnect() {
        AutoReconnect autoReconnect = ModuleHooks.get(AutoReconnect.class);
        if (autoReconnect != null) autoReconnect.toggle();
    }

    public static void reconnect() {
        AutoReconnect autoReconnect = ModuleHooks.get(AutoReconnect.class);
        if (autoReconnect == null || autoReconnect.lastServerConnection == null) return;
        var lastServer = autoReconnect.lastServerConnection;
        ConnectScreen.startConnecting(new TitleScreen(), Minecraft.getInstance(), lastServer.left(), lastServer.right(), false, null);
    }

    // Inventory Tweaks frame input (RenderSystem#flipFrame / Minecraft#tick)

    public static boolean frameInput() {
        InventoryTweaks tweaks = ModuleHooks.get(InventoryTweaks.class);
        return tweaks != null && tweaks.frameInput();
    }

    public static void onFlipFrame() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.player == null || !frameInput()) return;
        ((MinecraftInvoker) mc).void$handleKeybinds();
    }


}
