package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.world.WorldHooks;
import com.axell.voidclient.client.meteor.VoidCore;
import com.axell.voidclient.client.meteor.systems.modules.Modules;
import com.axell.voidclient.client.meteor.systems.modules.render.ESP;
import com.axell.voidclient.client.meteor.systems.modules.render.Freecam;
import com.axell.voidclient.client.meteor.utils.Utils;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Module system hooks in Entity (client side). */
@Mixin(Entity.class)
public abstract class ModuleEntityMixin {
	// Freecam and Highway Builder: route mouse look to their detached camera.
	@Inject(method = "turn", at = @At("HEAD"), cancellable = true)
	private void void$turn(double xo, double yo, CallbackInfo ci) {
		if (VoidCore.mc == null || (Object) this != VoidCore.mc.player || Modules.get() == null) return;

		Freecam freecam = Modules.get().get(Freecam.class);
		if (freecam != null && freecam.isActive()) {
			freecam.changeLookDirection(xo * 0.15, yo * 0.15);
			ci.cancel();
		} else if (WorldHooks.highwayBuilder() != null) {
			WorldHooks.highwayBuilder().changeLookDirection(xo * 0.15, yo * 0.15);
			ci.cancel();
		}
	}

	// ESP shows invisible entities it renders (Meteor: EntityMixin#isInvisibleToCanceller)
	@Inject(method = "isInvisibleTo", at = @At("RETURN"), cancellable = true)
	private void void$espInvisible(CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValueZ() || Modules.get() == null || !Utils.canUpdate()) return;
		ESP esp = Modules.get().get(ESP.class);
		if (esp != null && esp.isActive() && !esp.shouldSkip((Entity) (Object) this)) cir.setReturnValue(false);
	}
}
