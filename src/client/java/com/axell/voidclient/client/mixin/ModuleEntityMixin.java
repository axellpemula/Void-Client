package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.world.WorldHooks;
import com.axell.voidclient.client.meteor.VoidCore;
import com.axell.voidclient.client.meteor.systems.modules.Modules;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Module system hooks in Entity (client side). */
@Mixin(Entity.class)
public abstract class ModuleEntityMixin {
	// Highway Builder routes mouse look to its camera rotation.
	@Inject(method = "turn", at = @At("HEAD"), cancellable = true)
	private void void$turn(double xo, double yo, CallbackInfo ci) {
		if (VoidCore.mc == null || (Object) this != VoidCore.mc.player || Modules.get() == null) return;

		if (WorldHooks.highwayBuilder() != null) {
			WorldHooks.highwayBuilder().changeLookDirection(xo * 0.15, yo * 0.15);
			ci.cancel();
		}
	}

}
