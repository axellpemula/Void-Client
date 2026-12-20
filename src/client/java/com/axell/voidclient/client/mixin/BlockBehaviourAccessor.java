package com.axell.voidclient.client.mixin;

import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Access to BlockBehaviour#hasCollision for Void movement and navigation helpers. */
@Mixin(BlockBehaviour.class)
public interface BlockBehaviourAccessor {
	@Accessor("hasCollision")
	boolean void$hasCollision();
}
