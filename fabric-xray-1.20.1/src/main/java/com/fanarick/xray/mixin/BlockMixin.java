package com.fanarick.xray.mixin;

import com.fanarick.xray.XrayClient;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla normally omits an ore face when solid stone touches it.
 * Force that face into the terrain mesh when the neighbor is X-Ray terrain.
 */
@Mixin(Block.class)
public abstract class BlockMixin {
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private static void fanarickXray$showOreFaces(
        BlockState state,
        BlockView world,
        BlockPos pos,
        Direction side,
        BlockPos otherPos,
        CallbackInfoReturnable<Boolean> cir
    ) {
        if (XrayClient.isOre(state.getBlock())
            && XrayClient.isTransparentTerrain(world.getBlockState(otherPos).getBlock())) {
            cir.setReturnValue(true);
        }
    }
}
