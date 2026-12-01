package com.bracix.bjmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class BlackjackScreen extends Screen {
    public BlackjackScreen() {
        super(Text.literal("Blackjack"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("Deal"), b -> Bj.deal())
            .dimensions(width / 2 - 40, height / 2 + 40, 80, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Blackjack"), width / 2, height / 2 - 60, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Ti: " + (Bj.clicks == 0 ? "-" : Bj.me)), width / 2, height / 2 - 30, 0xFFFFFFFF);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Igrac: " + (Bj.clicks == 0 ? "-" : Bj.opp)), width / 2, height / 2 - 10, 0xFFFFFFFF);
    }
}
