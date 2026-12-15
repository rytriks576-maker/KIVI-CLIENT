package com.kivi.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KiviClickScreen extends Screen {
    private static final List<String> CATEGORIES =
            List.of("Combat", "Movement", "Render", "Player", "Misc");
    private static final Map<String, List<String>> MODULES = new LinkedHashMap<>();
    private static final Map<String, Boolean> ENABLED = new LinkedHashMap<>();
    private static final String[] THEMES = {"AQUA", "PURPLE", "RED", "BLUE", "GREEN"};
    private static int themeIndex = 0;
    private String search = "";

    static {
        MODULES.put("Combat", List.of("Crosshair", "Hit Sounds"));
        MODULES.put("Movement", List.of("Sprint Assist", "Toggle Sneak"));
        MODULES.put("Render", List.of("Full Bright", "Motion Blur", "Item Labels"));
        MODULES.put("Player", List.of("Armor HUD", "Held Item HUD", "Name Tags"));
        MODULES.put("Misc", List.of("Coordinates", "FPS Counter", "Clock"));
        MODULES.values().forEach(list -> list.forEach(name -> ENABLED.put(name, false)));
    }

    public KiviClickScreen() {
        super(Text.literal("KIVI CLIENT"));
    }

    private int accent() {
        return switch (THEMES[themeIndex]) {
            case "PURPLE" -> 0xFFB58CFF;
            case "RED" -> 0xFFFF7777;
            case "BLUE" -> 0xFF75AFFF;
            case "GREEN" -> 0xFF7DE0A0;
            default -> 0xFF75D9D0;
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int panelW = 174;
        int gap = 10;
        int totalW = CATEGORIES.size() * panelW + (CATEGORIES.size() - 1) * gap;
        int startX = (this.width - totalW) / 2;
        int top = Math.max(28, (this.height - 310) / 2);

        context.drawCenteredTextWithShadow(textRenderer, "K I V I   C L I E N T", width / 2, top - 23, accent());
        context.drawCenteredTextWithShadow(textRenderer, "RIGHT SHIFT  •  THEMES: " + THEMES[themeIndex], width / 2, top - 10, 0xFFB8C6CC);

        for (int c = 0; c < CATEGORIES.size(); c++) {
            String category = CATEGORIES.get(c);
            int x = startX + c * (panelW + gap);
            context.fill(x, top, x + panelW, top + 300, 0xE8171D22);
            context.fill(x, top, x + panelW, top + 2, accent());
            context.drawTextWithShadow(textRenderer, category, x + 12, top + 12, 0xFFFFFFFF);

            int y = top + 38;
            for (String module : MODULES.get(category)) {
                if (!search.isEmpty() && !module.toLowerCase().contains(search.toLowerCase())) continue;
                boolean active = ENABLED.get(module);
                context.drawText(textRenderer, module, x + 12, y + 4, active ? 0xFFFFFFFF : 0xFFB5BEC4, false);
                int toggleColor = active ? accent() : 0xFF465158;
                context.fill(x + panelW - 32, y + 3, x + panelW - 12, y + 15, toggleColor);
                context.fill(x + (active ? panelW - 19 : panelW - 31), y + 4,
                        x + (active ? panelW - 8 : panelW - 20), y + 14, 0xFFF2F5F5);
                y += 27;
            }
        }

        int themeY = top + 316;
        context.fill(width / 2 - 112, themeY, width / 2 + 112, themeY + 22, 0xE8171D22);
        context.drawCenteredTextWithShadow(textRenderer, "CLICK HERE TO CHANGE THEME", width / 2, themeY + 7, accent());
        context.drawCenteredTextWithShadow(textRenderer, "KIVI CLIENT  •  1.21.11", width / 2, themeY + 31, 0xFF9AA7AD);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelW = 174, gap = 10;
        int totalW = CATEGORIES.size() * panelW + (CATEGORIES.size() - 1) * gap;
        int startX = (width - totalW) / 2;
        int top = Math.max(28, (height - 310) / 2);

        if (mouseY >= top + 316 && mouseY <= top + 340
                && mouseX >= width / 2 - 112 && mouseX <= width / 2 + 112) {
            themeIndex = (themeIndex + 1) % THEMES.length;
            return true;
        }

        for (int c = 0; c < CATEGORIES.size(); c++) {
            int x = startX + c * (panelW + gap);
            if (mouseX < x || mouseX > x + panelW || mouseY < top + 38 || mouseY > top + 292) continue;
            int row = (int) ((mouseY - (top + 38)) / 27);
            List<String> list = MODULES.get(CATEGORIES.get(c));
            if (row >= 0 && row < list.size()) {
                String module = list.get(row);
                ENABLED.put(module, !ENABLED.get(module));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
