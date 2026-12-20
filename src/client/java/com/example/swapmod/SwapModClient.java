package com.example.swapmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public class SwapModClient implements ClientModInitializer {

    public static boolean attributeSwap = true;
    public static boolean autoMace = true;
    public static int swapSlot = 1;
    public static int maceSlot = 2;
    public static double maceRange = 3.0;

    private static boolean busy = false;
    private static int restoreSlot = -1;
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.swapmod.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_SHIFT, "category.swapmod"));

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hit) -> {
            if (!world.isClient || busy || !attributeSwap) return ActionResult.PASS;
            if (!(player instanceof ClientPlayerEntity p)) return ActionResult.PASS;
            if (p.getInventory().getStack(swapSlot).isEmpty()) return ActionResult.PASS;
            if (p.getInventory().selectedSlot == swapSlot)
