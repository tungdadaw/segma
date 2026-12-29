package com.citycredits.command;

import com.citycredits.finance.FinanceManager;
import com.citycredits.finance.PlayerFinanceData;
import com.citycredits.finance.PlayerFinanceState;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class CityCommand {
	private CityCommand() {}

	public static void register() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
				CommandManager.literal("city")
					.then(CommandManager.literal("start").executes(ctx -> {
						ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
						FinanceManager.start(player);
						return 1;
					
}))
					.then(CommandManager.literal("balance").executes(ctx -> {
						ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
						PlayerFinanceData d = PlayerFinanceState.get(player);
						ctx.getSource().sendFeedback(() -> Text.translatable("commands.city.balance", d.cash, d.bank, d.debt, d.creditRating, d.stars), false);
						return 1;
					
}))
					.then(CommandManager.literal("district")
						.then(CommandManager.argument("id", IntegerArgumentType.integer(1, 3)).executes(ctx -> {
							ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
							PlayerFinanceData d = PlayerFinanceState.get(player);
							d.district = IntegerArgumentType.getInteger(ctx, "id");
							PlayerFinanceState.get(player.getServer()).markDirty();
							ctx.getSource().sendFeedback(() -> Text.translatable("commands.city.district_set", d.district), false);
							return 1;
						
})))
					.then(CommandManager.literal("payday").requires(src -> src.hasPermissionLevel(2)).executes(ctx -> {
						ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
						PlayerFinanceData d = PlayerFinanceState.get(player);
						FinanceManager.applyDailyInterest(player, d);
						return 1;
					
}))
					.then(CommandManager.literal("money")
						.requires(src -> src.hasPermissionLevel(2))
						.then(CommandManager.literal("add")
							.then(CommandManager.argument("amount", IntegerArgumentType.integer(1)).executes(ctx -> {
								ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
								long amount = IntegerArgumentType.getInteger(ctx, "amount");
								FinanceManager.addCash(player, amount);
								ctx.getSource().sendFeedback(() -> Text.translatable("commands.city.money_added", amount), false);
								return 1;
							
}))))
					.then(CommandManager.literal("repay")
						.then(CommandManager.argument("amount", IntegerArgumentType.integer(1)).executes(ctx -> {
							ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
							long amount = IntegerArgumentType.getInteger(ctx, "amount");
							long repaid = FinanceManager.repay(player, amount);
							ctx.getSource().sendFeedback(() -> Text.translatable("commands.city.repaid", repaid), false);
							return 1;
						
})))
			)
		);
	
}
}