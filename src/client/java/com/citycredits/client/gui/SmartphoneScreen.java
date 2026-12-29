package com.citycredits.client.gui;

import com.citycredits.client.CityCreditsClient;
import com.citycredits.client.ClientFinanceCache;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class SmartphoneScreen extends Screen {
	public SmartphoneScreen() {
		super(Text.translatable("gui.citycredits.phone.title"));
	
}

	@Override
	protected void init() {
		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.citycredits.phone.refresh"), b -> CityCreditsClient.requestSync())
				.dimensions(this.width / 2 - 60, this.height - 40, 120, 20)
				.build());
		addDrawableChild(ButtonWidget.builder(Text.translatable("gui.citycredits.phone.close"), b -> close())
				.dimensions(this.width / 2 - 60, this.height - 18, 120, 16)
				.build());
	
}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		renderBackground(context);
		int cx = this.width / 2;
		int left = cx - 95;
		int top = this.height / 2 - 85;
		context.fill(left, top, left + 190, top + 140, 0xE0101010);
		context.drawBorder(left, top, 190, 140, 0xFF3A3A3A);

		int y = top + 8;
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, cx, y, 0xFFFFFF55);
		y += 16;

		String[] lines = new String[]{
			"Наличные: $" + ClientFinanceCache.cash,
			"Банк: $" + ClientFinanceCache.bank,
			"Долг: $" + ClientFinanceCache.debt,
			"Рейтинг: " + ClientFinanceCache.creditRating + "/1000",
			"Розыск: " + ClientFinanceCache.stars + "/5",
			"Просрочка: " + ClientFinanceCache.overdueDays
		};
		for (String line : lines) {
			context.drawTextWithShadow(this.textRenderer, line, left + 8, y, 0xFFFFFFFF);
			y += 12;
		
}
		super.render(context, mouseX, mouseY, delta);
	
}

	@Override
	public boolean shouldPause() {
		return false;
	
}
}