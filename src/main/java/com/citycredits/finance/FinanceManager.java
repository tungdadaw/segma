package com.citycredits.finance;

import com.citycredits.net.CityNetworking;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class FinanceManager {
	public static final int DAY_TICKS = 24000;
	public static final long START_CASH = 5000;

	private FinanceManager() {}

	public static void tick(MinecraftServer server) {
		if (server.getTicks() % 20 != 0) return;
		for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
			PlayerFinanceData data = PlayerFinanceState.get(player);
			if (!data.started) continue;
			data.interestTimer += 20;
			if (data.interestTimer >= DAY_TICKS) {
				data.interestTimer -= DAY_TICKS;
				applyDailyInterest(player, data);
			
}
		
}
	
}

	public static void applyDailyInterest(ServerPlayerEntity player, PlayerFinanceData data) {
		if (data.debt > 0) {
			double rate = interestRate(data.district);
			long interest = Math.round(data.debt * rate);
			data.debt += interest;
			data.overdueDays++;
			player.sendMessage(Text.translatable("message.citycredits.interest", interest, data.debt).formatted(Formatting.RED), false);
			if (data.overdueDays == 2) {
				player.sendMessage(Text.translatable("message.citycredits.overdue_warning").formatted(Formatting.DARK_RED), false);
			
}
		} else {
			if (data.overdueDays > 0) data.overdueDays--;
		
}
		PlayerFinanceState.get(player.getServer()).markDirty();
		CityNetworking.sync(player);
	
}

	public static double interestRate(int district) {
		return switch (district) {
			case 1 -> 0.15;
			case 2 -> 0.05;
			case 3 -> 0.02;
			default -> 0.05;
		};
	
}

	public static int hospitalCost(int district) {
		return switch (district) {
			case 1 -> 300;
			case 2 -> 1000;
			case 3 -> 2500;
			default -> 1000;
		};
	
}

	public static void start(ServerPlayerEntity player) {
		PlayerFinanceData data = PlayerFinanceState.get(player);
		if (data.started) {
			player.sendMessage(Text.translatable("message.citycredits.already_started").formatted(Formatting.YELLOW), false);
			return;
		
}
		data.started = true;
		data.cash = START_CASH;
		data.creditRating = 300;
		data.district = 0;
		PlayerFinanceState.get(player.getServer()).markDirty();
		player.sendMessage(Text.translatable("message.citycredits.started", START_CASH).formatted(Formatting.GOLD), false);
		CityNetworking.sync(player);
	
}

	public static void addCash(ServerPlayerEntity player, long amount) {
		PlayerFinanceData data = PlayerFinanceState.get(player);
		data.cash += amount;
		PlayerFinanceState.get(player.getServer()).markDirty();
		CityNetworking.sync(player);
	
}

	public static long repay(ServerPlayerEntity player, long amount) {
		PlayerFinanceData data = PlayerFinanceState.get(player);
		long remaining = Math.min(amount, data.debt);
		long fromCash = Math.min(remaining, data.cash);
		data.cash -= fromCash;
		remaining -= fromCash;
		long fromBank = Math.min(remaining, data.bank);
		data.bank -= fromBank;
		long repaid = fromCash + fromBank;
		data.debt -= repaid;
		if (data.debt == 0) {
			data.overdueDays = 0;
			data.creditRating = Math.min(1000, data.creditRating + 50);
			player.sendMessage(Text.translatable("message.citycredits.debt_cleared").formatted(Formatting.GREEN), false);
		
}
		PlayerFinanceState.get(player.getServer()).markDirty();
		CityNetworking.sync(player);
		return repaid;
	
}
}