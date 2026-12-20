package com.axell.voidclient.client.mixin;

import com.axell.voidclient.client.meteor.systems.modules.world.HighwayBuilder;
import com.axell.voidclient.client.meteor.systems.modules.player.PickHooks;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.phys.HitResult;
import com.axell.voidclient.client.meteor.systems.modules.Modules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Module system hooks in GameRenderer. 26.1 moved the FOV calculation to Camera (ModuleCameraMixin). */
@Mixin(GameRenderer.class)
public abstract class ModuleGameRendererMixin {
	//? if <26.1 {
	// Highway Builder: pick with its temporary camera rotation.
	@Inject(method = "pick", at = @At("HEAD"), cancellable = true)
	private void void$highwayBuilderPick(float partialTicks, CallbackInfo ci) {
		if (Modules.get() == null) return;
		HighwayBuilder highwayBuilder = Modules.get().get(HighwayBuilder.class);
		Entity cameraEntity = Minecraft.getInstance().getCameraEntity();
		if (highwayBuilder == null || !highwayBuilder.startPick(cameraEntity)) return;

		ci.cancel();
		try {
			((GameRenderer) (Object) this).pick(partialTicks);
		} finally {
			highwayBuilder.endPick(cameraEntity);
		}
	}
	//?}

	//? if <1.21.11 {
	/*// NoMiningTrace / LiquidInteract (1.21.11+: LocalPlayer#pick, see ModulePlayerLocalPlayerMixin)
	@ModifyReturnValue(method = "pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;", at = @At("RETURN"))
	private HitResult void$noMiningTrace(HitResult original, @Local HitResult blockHitResult) {
		return PickHooks.noMiningTrace(original, blockHitResult);
	}

	@WrapOperation(method = "pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;pick(DFZ)Lnet/minecraft/world/phys/HitResult;"))
	private HitResult void$liquidInteract(Entity entity, double distance, float partialTicks, boolean fluids, Operation<HitResult> original) {
		return PickHooks.liquidInteract(entity, distance, partialTicks, fluids, original);
	}
	*///?}
}
