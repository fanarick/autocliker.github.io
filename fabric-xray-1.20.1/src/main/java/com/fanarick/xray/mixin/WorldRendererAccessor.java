package com.fanarick.xray.mixin;

import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(WorldRenderer.class)
public interface WorldRendererAccessor {
    @Invoker("scheduleTerrainUpdate")
    void fanarickXray$scheduleTerrainUpdate();

    @Invoker("scheduleBlockRenders")
    void fanarickXray$scheduleBlockRenders(
        int minX, int minY, int minZ,
        int maxX, int maxY, int maxZ
    );
}
