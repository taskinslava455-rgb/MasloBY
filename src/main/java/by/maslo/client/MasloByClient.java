package by.maslo.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class MasloByClient implements ClientModInitializer {
    private static KeyMapping openMenu;
    public static boolean autoSprint = false;

    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.maslo_by.open_menu",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) {
                client.setScreen(new MasloMenuScreen());
            }

            if (autoSprint && client.player != null && client.options.keyUp.isDown()
                    && !client.player.isCrouching() && client.player.getFoodData().getFoodLevel() > 6) {
                client.player.setSprinting(true);
            }
        });
    }
}
