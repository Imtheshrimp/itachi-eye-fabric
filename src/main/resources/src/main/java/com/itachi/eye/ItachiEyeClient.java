package com.itachi.eye;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ItachiEyeClient implements ClientModInitializer {
    // Мы включаем эффект сразу для теста
    public static boolean isActivated = true;

    @Override
    public void onInitializeClient() {
        // Эта часть отвечает за отрисовку глаза над хотбаром
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            if (isActivated) {
                renderEye(drawContext);
            }
        });
    }

    private void renderEye(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options.getGuiScale() == 0) return;

        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        
        // Координаты: центр экрана по горизонтали, чуть выше хотбара по вертикали
        int x = width / 2 - 8;
        int y = height - 35;

        // Так как картинки у нас пока нет, рисуем красный квадрат (заглушку)
        // Когда у тебя будет картинка, мы заменим эту строку
        context.fill(x, y, x + 16, y + 16, 0xFFFF0000);
    }
}
