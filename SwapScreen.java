package com.example.swapmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class SwapScreen extends Screen {

    private ButtonWidget swapButton;
    private ButtonWidget maceButton;
    private ButtonWidget swapSlotButton;
    private ButtonWidget maceSlotButton;

    public SwapScreen() {
        super(Text.literal("Swap Mod"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 55;

        swapButton = addDrawableChild(ButtonWidget.builder(Text.empty(), b -> {
            SwapModClient.attributeSwap = !SwapModClient.attributeSwap;
            refresh();
        }).dimensions(cx - 100, y, 200, 20).build());

        maceButton = addDrawableChild(ButtonWidget.builder(Text.empty(), b -> {
            SwapModClient.autoMace = !SwapModClient.autoMace;
            refresh();
        }).dimensions(cx - 100, y + 26, 200, 20).build());

        swapSlotButton = addDrawableChild(ButtonWidget.builder(Text.empty(), b -> {
            SwapModClient.swapSlot = (SwapModClient.swapSlot + 1) % 9;
            refresh();
        }).dimensions(cx - 100, y + 60, 200, 20).build());

        maceSlotButton = addDrawableChild(ButtonWidget.builder(Text.empty(), b -> {
            SwapModClient.maceSlot = (SwapModClient.maceSlot + 1) % 9;
            refresh();
        }).dimensions(cx - 100, y + 86, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(cx - 100, y + 120, 200, 20).build());

        refresh();
    }

    private void refresh() {
        swapButton.setMessage(Text.literal("[1] Attribute swap (left click): " + onOff(SwapModClient.attributeSwap)));
        maceButton.setMessage(Text.literal("[2] Auto mace (in the air): " + onOff(SwapModClient.autoMace)));
        swapSlotButton.setMessage(Text.literal("Swap item hotbar slot: " + (SwapModClient.swapSlot + 1)));
        maceSlotButton.setMessage(Text.literal("Mace hotbar slot: " + (SwapModClient.maceSlot + 1)));
    }

    private static String onOff(boolean v) {
        return v ? "ON" : "OFF";
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // Number keys 1 and 2 toggle the two features while the menu is open.
        if (keyCode == GLFW.GLFW_KEY_1 || keyCode == GLFW.GLFW_KEY_KP_1) {
            SwapModClient.attributeSwap = !SwapModClient.attributeSwap;
            refresh();
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_2 || keyCode == GLFW.GLFW_KEY_KP_2) {
            SwapModClient.autoMace = !SwapModClient.autoMace;
            refresh();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 80, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
