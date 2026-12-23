package com.fanarick.xray.mixin;

import com.fanarick.xray.XrayClient;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * When X-Ray is active, give all lightmap cells maximum brightness.
 * The regular vanilla calculation resumes immediately when X-Ray is disabled.
 */
@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @Inject(method = "getBrightness", at = @At("HEAD"), cancellable = true)
    private static void fanarickXray$fullbright(
        DimensionType dimensionType,
        int lightLevel,
        CallbackInfoReturnable<Float> cir
    ) {
        if (XrayClient.isEnabled()) {
            cir.setReturnValue(1.0F);
        }
    }
}
