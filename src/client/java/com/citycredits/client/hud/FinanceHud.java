package com.citycredits.client.hud;

import com.citycredits.client.ClientFinanceCache;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class FinanceHud {
	private FinanceHud() {}

	public static void register() {
		HudRenderCallback.EVENT.register((context, tickDelta) -> {
			if (!ClientFinanceCache.started) return;
			MinecraftClient client = MinecraftClient.getInstance();
			if (client.player == null || client.options.hudHidden) return;
			TextRenderer tr = client.textRenderer;

			int x = 4;
			int y = 4;
			int lineHeight = 10;
			int color = 0xFFFFFFFF;

			context.drawTextWithShadow(tr, "Наличные: $" + ClientFinanceCache.cash, x, y, color);
			y += lineHeight;
			context.drawTextWithShadow(tr, "Банк: $" + ClientFinanceCache.bank, x, y, color);
			y += lineHeight;
			int debtColor = ClientFinanceCache.debt > 0 ? 0xFFFF5555 : color;
			context.drawTextWithShadow(tr, "Долг: $" + ClientFinanceCache.debt, x, y, debtColor);
			y += lineHeight;
			context.drawTextWithShadow(tr, "Рейтинг: " + ClientFinanceCache.creditRating + "/1000", x, y, color);
			y += lineHeight;
			String stars = "★".repeat(Math.max(0, ClientFinanceCache.stars));
			int starsColor = ClientFinanceCache.stars > 0 ? 0xFFFF5555 : 0xFF888888;
			context.drawTextWithShadow(tr, "Розыск: " + (stars.isEmpty() ? "-" : stars), x, y, starsColor);
			});
	
}
}