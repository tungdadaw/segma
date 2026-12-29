package com.citycredits.item;

import com.citycredits.CityCreditsMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
	public static final Item SMARTPHONE = register("smartphone",
			new SmartphoneItem(new Item.Settings().maxCount(1)));

	private ModItems() {}

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, new Identifier(CityCreditsMod.MOD_ID, name), item);
	
}

	public static void register() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(SMARTPHONE));
	
}
}