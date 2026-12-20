package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.Modules;
import com.axell.voidclient.client.meteor.systems.modules.render.Freecam;
import com.axell.voidclient.client.meteor.systems.modules.render.Zoom;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Module system hooks in the in-game HUD. */
@Mixin(Gui.class)
public abstract class ModuleGuiMixin {
	//? if >=26.1 {
	/*@Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
	*///?} else {
	@Inject(method = "render", at = @At("HEAD"), cancellable = true)
	//?}
	private void void$hideHud(CallbackInfo ci) {
		Zoom zoom = Modules.get() == null ? null : Modules.get().get(Zoom.class);
		if (zoom != null && zoom.shouldHideHud()) ci.cancel();
	}

	// Freecam: keep the crosshair while the camera is detached
	//? if >=26.1 {
	/*@ModifyExpressionValue(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
	*///?} else {
	@ModifyExpressionValue(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
	//?}
	private boolean void$freecamCrosshair(boolean firstPerson) {
		return firstPerson || (Modules.get() != null && Modules.get().isActive(Freecam.class));
	}
}
