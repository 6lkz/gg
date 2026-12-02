package dev.unstable.combattrainer;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class TrainerScreen extends Screen {
    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 238;

    public TrainerScreen() {
        super(Component.literal("Combat Trainer"));
        TrainerConfig.load();
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int buttonWidth = 144;
        int gap = 12;
        int rightColumn = left + PANEL_WIDTH - buttonWidth - 20;

        addRenderableWidget(Button.builder(toggleLabel("Lunge Macro", TrainerConfig.isLungeEnabled()), button -> {
            TrainerConfig.setLungeEnabled(!TrainerConfig.isLungeEnabled());
            rebuildWidgets();
        }).bounds(left + 20, top + 82, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Run Lunge Test"), button -> {
            if (TrainerConfig.isLungeEnabled()) {
                ScenarioRunner.runLungeSwapSimulation();
            }
        }).bounds(left + 20, top + 110, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleLabel("Auto Mace", TrainerConfig.isAutoMaceEnabled()), button -> {
            TrainerConfig.setAutoMaceEnabled(!TrainerConfig.isAutoMaceEnabled());
            rebuildWidgets();
        }).bounds(rightColumn, top + 82, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Run Auto Mace Test"), button -> {
            if (TrainerConfig.isAutoMaceEnabled()) {
                ScenarioRunner.runAutoMaceSimulation();
            }
        }).bounds(rightColumn, top + 110, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + (PANEL_WIDTH - 100) / 2, top + 194, 100, 20)
                .build());
    }

    private static Component toggleLabel(String name, boolean enabled) {
        return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);

        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xF0181B24);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 2, 0xFF8B5CF6);

        graphics.drawCenteredString(this.font, this.title, this.width / 2, top + 15, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font,
                Component.literal("SYNTHETIC ANTI-CHEAT TESTING"),
                this.width / 2, top + 35, 0xFFB9A5FF);

        graphics.drawString(this.font, Component.literal("LUNGE MACRO"), left + 20, top + 62, 0xFFFFFFFF);
        graphics.drawString(this.font, Component.literal("AUTO MACE"), left + PANEL_WIDTH - 164, top + 62, 0xFFFFFFFF);

        graphics.drawCenteredString(this.font,
                Component.literal("Tests write event markers only. No combat actions are performed."),
                this.width / 2, top + 153, 0xFFB8C0CC);
        graphics.drawCenteredString(this.font,
                Component.literal("Log: .minecraft/config/combat-trainer/events.jsonl"),
                this.width / 2, top + 168, 0xFF8F9AAA);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
