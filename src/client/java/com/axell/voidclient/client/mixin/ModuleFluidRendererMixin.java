/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Modified for Void Client by xVoid Axell, 2026 (GPL-3.0 section 5a).
 * Original: https://github.com/MeteorDevelopment/meteor-client/blob/e558115690/src/main/java/meteordevelopment/meteorclient/mixin/FluidRendererMixin.java
 */

package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.world.WorldHooks;
import com.axell.voidclient.client.meteor.utils.render.color.Color;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=26.1 {
/*import net.minecraft.client.renderer.block.FluidRenderer;
import net.minecraft.util.ARGB;
*///?} else {
import net.minecraft.client.renderer.block.LiquidBlockRenderer;
//?}

// Void: custom lava color.
//? if >=26.1 {
/*@Mixin(FluidRenderer.class)
*///?} else {
@Mixin(LiquidBlockRenderer.class)
//?}
public abstract class ModuleFluidRendererMixin {
	@Unique
	private static final ThreadLocal<Color> VOID$LAVA = new ThreadLocal<>();

	@Inject(method = "tesselate", at = @At("HEAD"))
	private void void$rememberLavaColor(CallbackInfo ci, @Local(argsOnly = true) FluidState fluidState) {
		VOID$LAVA.set(WorldHooks.lavaColor(fluidState));
	}

	//? if >=26.1 {
	/*@Inject(method = "vertex", at = @At("HEAD"), cancellable = true)
	private void void$lavaVertex(VertexConsumer builder, float x, float y, float z, int color, float u, float v, int lightCoords, CallbackInfo ci) {
		Color lava = VOID$LAVA.get();
		if (lava == null) return;
		builder.addVertex(x, y, z).setColor(lava.r, lava.g, lava.b, lava.a).setUv(u, v).setLight(lightCoords).setNormal(0.0f, 1.0f, 0.0f);
		ci.cancel();
	}
	*///?} else {
	@Inject(method = "vertex", at = @At("HEAD"), cancellable = true)
	private void void$lavaVertex(VertexConsumer builder, float x, float y, float z, float red, float green, float blue, float u, float v, int light, CallbackInfo ci) {
		Color lava = VOID$LAVA.get();
		if (lava == null) return;
		builder.addVertex(x, y, z).setColor(lava.r, lava.g, lava.b, lava.a).setUv(u, v).setLight(light).setNormal(0.0f, 1.0f, 0.0f);
		ci.cancel();
	}
	//?}
}
