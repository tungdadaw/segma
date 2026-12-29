package com.citycredits.item;

import com.citycredits.net.CityNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SmartphoneItem extends Item {
	public SmartphoneItem(Settings settings) {
		super(settings);
	
}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		if (!world.isClient && user instanceof ServerPlayerEntity serverPlayer) {
			CityNetworking.openPhone(serverPlayer);
		
}
		return TypedActionResult.success(user.getStackInHand(hand), world.isClient());
	
}
}