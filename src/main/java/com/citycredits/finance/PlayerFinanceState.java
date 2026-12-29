package com.citycredits.finance;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.PersistentState;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerFinanceState extends PersistentState {
	private static final String KEY = "citycredits_finance";

	private final Map<UUID, PlayerFinanceData> players = new HashMap<>();

	public static PlayerFinanceState get(MinecraftServer server) {
		return server.getOverworld().getPersistentStateManager().getOrCreate(PlayerFinanceState::fromNbt, KEY);
	
}

	public static PlayerFinanceData get(ServerPlayerEntity player) {
		PlayerFinanceState state = get(player.getServer());
		return state.players.computeIfAbsent(player.getUuid(), id -> new PlayerFinanceData());
	
}

	public static PlayerFinanceState fromNbt(NbtCompound nbt) {
		PlayerFinanceState state = new PlayerFinanceState();
		NbtCompound list = nbt.getCompound("players");
		for (String key : list.getKeys()) {
			try {
				UUID uuid = UUID.fromString(key);
				PlayerFinanceData data = new PlayerFinanceData();
				data.readNbt(list.getCompound(key));
				state.players.put(uuid, data);
			} catch (IllegalArgumentException ignored) {
			}
		
}
		return state;
	
}

	@Override
	public NbtCompound writeNbt(NbtCompound nbt) {
		NbtCompound list = new NbtCompound();
		for (Map.Entry<UUID, PlayerFinanceData> e : players.entrySet()) {
			list.put(e.getKey().toString(), e.getValue().writeNbt(new NbtCompound()));
		
}
		nbt.put("players", list);
		return nbt;
	
}
}