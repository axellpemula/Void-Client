package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.world.WorldHooks;
import com.axell.voidclient.client.meteor.systems.modules.world.HighwayBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import net.minecraft.client.Camera;

/** Highway Builder keeps its independent camera rotation. */
@Mixin(Camera.class)
public abstract class ModuleCameraMixin {
	//? if >=26.1 {
	/*@ModifyArg(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"), index = 0)
	*///?} else {
	@ModifyArg(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"), index = 0)
	//?}
	private float void$highwayBuilderYaw(float yaw) {
		HighwayBuilder highwayBuilder = WorldHooks.highwayBuilder();
		return highwayBuilder != null ? highwayBuilder.cameraYaw : yaw;
	}

	//? if >=26.1 {
	/*@ModifyArg(method = "alignWithEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"), index = 1)
	*///?} else {
	@ModifyArg(method = "setup", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation(FF)V"), index = 1)
	//?}
	private float void$highwayBuilderPitch(float pitch) {
		HighwayBuilder highwayBuilder = WorldHooks.highwayBuilder();
		return highwayBuilder != null ? highwayBuilder.cameraPitch : pitch;
	}
}
