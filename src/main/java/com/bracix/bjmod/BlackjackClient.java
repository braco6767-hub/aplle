package com.bracix.bjmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public class BlackjackClient implements ClientModInitializer {
    private static KeyBinding dealKey;

    @Override
    public void onInitializeClient() {
        // /bj otvara ekran sa dugmetom Deal
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommandManager.literal("bj").executes(ctx -> {
                MinecraftClient mc = MinecraftClient.getInstance();
                mc.send(() -> mc.setScreen(new BlackjackScreen()));
                return 1;
            }))
        );

        // taster K: naizmenicno pobedjuje igrac, pa ti
        KeyBinding.Category cat = KeyBinding.Category.create(Identifier.of("bjmod", "blackjack"));
        dealKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("key.bjmod.deal", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_K, cat));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null) return;

            while (dealKey.wasPressed()) {
                Bj.deal();
                mc.player.sendMessage(Text.literal(Bj.clicks % 2 == 1 ? "Igrac pobedjuje" : "Ti pobedjujes"), true);
            }

            if (mc.crosshairTarget instanceof EntityHitResult ehr
                    && ehr.getEntity() instanceof ItemFrameEntity frame
                    && frame.getHeldItemStack().isOf(Items.FILLED_MAP)) {
                String txt = Bj.forFrame(frame.getId());
                if (txt != null) mc.player.sendMessage(Text.literal(txt), true);
            }
        });
    }
}
