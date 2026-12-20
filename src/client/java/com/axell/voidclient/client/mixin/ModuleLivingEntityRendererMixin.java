/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 *
 * Modified for Void Client by xVoid Axell, 2026 (GPL-3.0 section 5a).
 * Original: https://github.com/MeteorDevelopment/meteor-client/blob/e558115690/src/main/java/meteordevelopment/meteorclient/mixin/LivingEntityRendererMixin.java
 */

package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.mixininterface.IEntityRenderState;
import com.axell.voidclient.client.meteor.systems.modules.ModuleHooks;
import com.axell.voidclient.client.meteor.systems.modules.Modules;
import com.axell.voidclient.client.meteor.systems.modules.render.Freecam;
import com.axell.voidclient.client.meteor.systems.modules.render.NoRender;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyExpressionValue;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Freecam name tags and NoRender dead-entity visibility hook. */
@Mixin(LivingEntityRenderer.class)
public abstract class ModuleLivingEntityRendererMixin {
	@ModifyExpressionValue(method = "shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getCameraEntity()Lnet/minecraft/world/entity/Entity;"))
	private Entity void$freecamName(Entity cameraEntity) {
		return Modules.get() != null && Modules.get().isActive(Freecam.class) ? null : cameraEntity;
	}

	@Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
	private void void$noRenderDead(CallbackInfo ci, @Local(argsOnly = true) LivingEntityRenderState state) {
		Entity entity = ((IEntityRenderState) state).void$getEntity();
		if (entity instanceof LivingEntity living && living.isDeadOrDying() && ModuleHooks.noRender(NoRender::noDeadEntities)) ci.cancel();
	}
}
