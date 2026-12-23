package com.fanarick.xray;

import java.util.Set;

import org.lwjgl.glfw.GLFW;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

import com.fanarick.xray.mixin.WorldRendererAccessor;
import com.fanarick.xray.mixin.LightmapTextureManagerAccessor;

public final class XrayClient implements ClientModInitializer {
    // Only solid terrain/building blocks are included here. Water and lava are
    // deliberately not registered for translucent rendering.
    private static final Set<Block> HIDDEN_TERRAIN = Set.of(
        Blocks.STONE,
        Blocks.GRANITE,
        Blocks.POLISHED_GRANITE,
        Blocks.DIORITE,
        Blocks.POLISHED_DIORITE,
        Blocks.ANDESITE,
        Blocks.POLISHED_ANDESITE,
        Blocks.COBBLESTONE,
        Blocks.MOSSY_COBBLESTONE,
        Blocks.STONE_BRICKS,
        Blocks.MOSSY_STONE_BRICKS,
        Blocks.CRACKED_STONE_BRICKS,
        Blocks.CHISELED_STONE_BRICKS,
        Blocks.DEEPSLATE,
        Blocks.COBBLED_DEEPSLATE,
        Blocks.POLISHED_DEEPSLATE,
        Blocks.DEEPSLATE_BRICKS,
        Blocks.DEEPSLATE_TILES,
        Blocks.REINFORCED_DEEPSLATE,
        Blocks.TUFF,
        Blocks.CALCITE,
        Blocks.DRIPSTONE_BLOCK,
        Blocks.MOSS_BLOCK,
        Blocks.NETHERRACK,
        Blocks.BLACKSTONE,
        Blocks.POLISHED_BLACKSTONE,
        Blocks.POLISHED_BLACKSTONE_BRICKS,
        Blocks.BASALT,
        Blocks.POLISHED_BASALT,
        Blocks.SMOOTH_BASALT,
        Blocks.NETHER_BRICKS,
        Blocks.CRACKED_NETHER_BRICKS,
        Blocks.CHISELED_NETHER_BRICKS,
        Blocks.RED_NETHER_BRICKS,
        Blocks.SOUL_SAND,
        Blocks.SOUL_SOIL,
        Blocks.MAGMA_BLOCK,
        Blocks.GLOWSTONE,
        Blocks.END_STONE,
        Blocks.END_STONE_BRICKS,
        Blocks.PURPUR_BLOCK,
        Blocks.PURPUR_PILLAR,
        Blocks.OBSIDIAN,
        Blocks.CRYING_OBSIDIAN,
        Blocks.PRISMARINE,
        Blocks.PRISMARINE_BRICKS,
        Blocks.DARK_PRISMARINE,
        Blocks.QUARTZ_BLOCK,
        Blocks.CHISELED_QUARTZ_BLOCK,
        Blocks.QUARTZ_BRICKS,
        Blocks.SMOOTH_QUARTZ,
        Blocks.BRICKS,
        Blocks.GRAVEL,
        Blocks.DIRT,
        Blocks.COARSE_DIRT,
        Blocks.ROOTED_DIRT,
        Blocks.GRASS_BLOCK,
        Blocks.PODZOL,
        Blocks.MYCELIUM,
        Blocks.SAND,
        Blocks.RED_SAND,
        Blocks.SANDSTONE,
        Blocks.CHISELED_SANDSTONE,
        Blocks.CUT_SANDSTONE,
        Blocks.SMOOTH_SANDSTONE,
        Blocks.RED_SANDSTONE,
        Blocks.CHISELED_RED_SANDSTONE,
        Blocks.CUT_RED_SANDSTONE,
        Blocks.SMOOTH_RED_SANDSTONE,
        Blocks.CLAY,
        Blocks.MUD,
        Blocks.PACKED_MUD,
        Blocks.MUD_BRICKS
    );

    private static final Set<Block> ORES = Set.of(
        Blocks.COAL_ORE,
        Blocks.DEEPSLATE_COAL_ORE,
        Blocks.IRON_ORE,
        Blocks.DEEPSLATE_IRON_ORE,
        Blocks.COPPER_ORE,
        Blocks.DEEPSLATE_COPPER_ORE,
        Blocks.GOLD_ORE,
        Blocks.DEEPSLATE_GOLD_ORE,
        Blocks.REDSTONE_ORE,
        Blocks.DEEPSLATE_REDSTONE_ORE,
        Blocks.LAPIS_ORE,
        Blocks.DEEPSLATE_LAPIS_ORE,
        Blocks.DIAMOND_ORE,
        Blocks.DEEPSLATE_DIAMOND_ORE,
        Blocks.EMERALD_ORE,
        Blocks.DEEPSLATE_EMERALD_ORE,
        Blocks.NETHER_GOLD_ORE,
        Blocks.NETHER_QUARTZ_ORE,
        Blocks.ANCIENT_DEBRIS
    );

    private static boolean enabled = true;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.fanarick_xray.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_X,
            "category.fanarick_xray"
        ));

        applyRenderLayers();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                if (client.currentScreen == null) {
                    toggle(client);
                }
            }
        });
    }

    private static void applyRenderLayers() {
        RenderLayer layer = enabled ? RenderLayer.getTranslucent() : RenderLayer.getSolid();
        BlockRenderLayerMap.INSTANCE.putBlocks(layer, HIDDEN_TERRAIN.toArray(new Block[0]));
    }

    private static void toggle(MinecraftClient client) {
        enabled = !enabled;
        applyRenderLayers();

        LightmapTextureManager lightmap = client.gameRenderer.getLightmapTextureManager();
        ((LightmapTextureManagerAccessor) lightmap).fanarickXray$setDirty(true);
        lightmap.update(1.0F);

        if (client.world != null && client.player != null && client.worldRenderer != null) {
            WorldRendererAccessor renderer = (WorldRendererAccessor) client.worldRenderer;
            renderer.fanarickXray$scheduleTerrainUpdate();

            int radius = (client.options.getViewDistance().getValue() + 1) * 16;
            BlockPos playerPos = client.player.getBlockPos();
            renderer.fanarickXray$scheduleBlockRenders(
                playerPos.getX() - radius,
                client.world.getBottomY(),
                playerPos.getZ() - radius,
                playerPos.getX() + radius,
                client.world.getTopY(),
                playerPos.getZ() + radius
            );
        }

        if (client.player != null) {
            client.player.sendMessage(
                Text.translatable(enabled
                    ? "message.fanarick_xray.enabled"
                    : "message.fanarick_xray.disabled"),
                true
            );
        }
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static boolean isOre(Block block) {
        return ORES.contains(block);
    }

    public static boolean isHiddenTerrain(Block block) {
        return HIDDEN_TERRAIN.contains(block);
    }
}
