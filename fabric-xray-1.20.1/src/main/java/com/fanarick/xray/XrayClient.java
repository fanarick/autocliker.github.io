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
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;

import com.fanarick.xray.mixin.WorldRendererAccessor;

/**
 * Client-side X-Ray toggle for Minecraft 1.20.1.
 * Press X to switch between translucent terrain and normal terrain.
 */
public final class XrayClient implements ClientModInitializer {
    private static final Set<Block> TRANSPARENT_TERRAIN = Set.of(
        Blocks.STONE,
        Blocks.GRANITE,
        Blocks.POLISHED_GRANITE,
        Blocks.DIORITE,
        Blocks.POLISHED_DIORITE,
        Blocks.ANDESITE,
        Blocks.POLISHED_ANDESITE,
        Blocks.DEEPSLATE,
        Blocks.COBBLED_DEEPSLATE,
        Blocks.POLISHED_DEEPSLATE,
        Blocks.DEEPSLATE_BRICKS,
        Blocks.DEEPSLATE_TILES,
        Blocks.REINFORCED_DEEPSLATE,
        Blocks.TUFF,
        Blocks.CALCITE,
        Blocks.DRIPSTONE_BLOCK,
        Blocks.NETHERRACK,
        Blocks.BLACKSTONE,
        Blocks.POLISHED_BLACKSTONE,
        Blocks.POLISHED_BLACKSTONE_BRICKS,
        Blocks.BASALT,
        Blocks.POLISHED_BASALT,
        Blocks.SMOOTH_BASALT,
        Blocks.END_STONE,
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

        applyRenderLayer();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                if (client.currentScreen == null) {
                    toggle(client);
                }
            }
        });
    }

    private static void toggle(MinecraftClient client) {
        enabled = !enabled;
        applyRenderLayer();

        if (client.worldRenderer != null) {
            ((WorldRendererAccessor) client.worldRenderer).fanarickXray$scheduleTerrainUpdate();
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

    private static void applyRenderLayer() {
        BlockRenderLayerMap.INSTANCE.putBlocks(
            enabled ? RenderLayer.getTranslucent() : RenderLayer.getSolid(),
            TRANSPARENT_TERRAIN.toArray(new Block[0])
        );
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static boolean isOre(Block block) {
        return ORES.contains(block);
    }

    public static boolean isTransparentTerrain(Block block) {
        return TRANSPARENT_TERRAIN.contains(block);
    }
}
