package com.citycredits.net;

import com.citycredits.CityCreditsMod;
import com.citycredits.finance.PlayerFinanceData;
import com.citycredits.finance.PlayerFinanceState;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public final class CityNetworking {
	public static final Identifier SYNC_FINANCE = new Identifier(CityCreditsMod.MOD_ID, "sync_finance");
	public static final Identifier OPEN_PHONE = new Identifier(CityCreditsMod.MOD_ID, "open_phone");
	public static final Identifier REQUEST_SYNC = new Identifier(CityCreditsMod.MOD_ID, "request_sync");

	private CityNetworking() {}

	public static void registerServer() {
		ServerPlayNetworking.registerGlobalReceiver(REQUEST_SYNC, (server, player, handler, buf, responseSender) ->
				server.execute(() -> sync(player)));
	
}

	public static void sync(ServerPlayerEntity player) {
		PlayerFinanceData data = PlayerFinanceState.get(player);
		PacketByteBuf buf = PacketByteBufs.create();
		data.writeBuf(buf);
		ServerPlayNetworking.send(player, SYNC_FINANCE, buf);
	
}

	public static void openPhone(ServerPlayerEntity player) {
		sync(player);
		ServerPlayNetworking.send(player, OPEN_PHONE, PacketByteBufs.create());
	
}
}