package by.maslo.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class MasloMenuScreen extends Screen {
    public MasloMenuScreen() {
        super(Component.literal("Maslo BY"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addRenderableWidget(Button.builder(
                Component.literal("Auto Sprint: " + (MasloByClient.autoSprint ? "ON" : "OFF")),
                button -> {
                    MasloByClient.autoSprint = !MasloByClient.autoSprint;
                    button.setMessage(Component.literal("Auto Sprint: " + (MasloByClient.autoSprint ? "ON" : "OFF")));
                }
        ).bounds(centerX - 100, centerY - 10, 200, 24).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Закрыть"),
                button -> this.onClose()
        ).bounds(centerX - 100, centerY + 22, 200, 24).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, "MASLO BY", this.width / 2, this.height / 2 - 55, 0xFFD6A6FF);
        graphics.drawCenteredString(this.font, "Fabric 1.21.11", this.width / 2, this.height / 2 - 37, 0xFFFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
