package com.citycredits.client;

import com.citycredits.client.gui.SmartphoneScreen;
import com.citycredits.client.hud.FinanceHud;
import com.citycredits.finance.PlayerFinanceData;
import com.citycredits.net.CityNetworking;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;

public class CityCreditsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FinanceHud.register();

		ClientPlayNetworking.registerGlobalReceiver(CityNetworking.SYNC_FINANCE, (client, handler, buf, responseSender) -> {
			PlayerFinanceData snapshot = readSnapshot(buf);
			client.execute(() -> ClientFinanceCache.apply(snapshot));
		
});

		ClientPlayNetworking.registerGlobalReceiver(CityNetworking.OPEN_PHONE, (client, handler, buf, responseSender) -> {
			client.execute(() -> MinecraftClient.getInstance().setScreen(new SmartphoneScreen()));
		
});
	
}

	private static PlayerFinanceData readSnapshot(PacketByteBuf buf) {
		PlayerFinanceData d = new PlayerFinanceData();
		d.cash = buf.readVarLong();
		d.bank = buf.readVarLong();
		d.debt = buf.readVarLong();
		d.creditRating = buf.readVarInt();
		d.stars = buf.readVarInt();
		d.overdueDays = buf.readVarInt();
		d.district = buf.readVarInt();
		d.started = buf.readBoolean();
		d.interestTimer = buf.readVarLong();
		return d;
	
}

	public static void requestSync() {
		ClientPlayNetworking.send(CityNetworking.REQUEST_SYNC, PacketByteBufs.create());
	
}
}