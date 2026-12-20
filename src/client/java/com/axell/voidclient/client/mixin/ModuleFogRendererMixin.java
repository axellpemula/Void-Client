/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Modified for Void Client by xVoid Axell, 2026 (GPL-3.0 section 5a).
 * Original: https://github.com/MeteorDevelopment/meteor-client/blob/e558115690/src/main/java/meteordevelopment/meteorclient/mixin/FogRendererMixin.java
 */

package com.axell.voidclient.client.mixin;

import org.joml.Vector4f;
import com.axell.voidclient.client.meteor.systems.modules.world.WorldHooks;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;

/** Void ambient fog color hook. */
@Mixin(FogRenderer.class)
public abstract class ModuleFogRendererMixin {
	// Ambience: custom fog color
	@ModifyVariable(method = "updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V", at = @At("HEAD"), argsOnly = true)
	private Vector4f void$fogColor(Vector4f fogColor) {
		return WorldHooks.fogColor(fogColor);
	}

}
