package com.citycredits;

import com.citycredits.command.CityCommand;
import com.citycredits.finance.FinanceManager;
import com.citycredits.item.ModItems;
import com.citycredits.net.CityNetworking;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CityCreditsMod implements ModInitializer {
	public static final String MOD_ID = "citycredits";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.register();
		CityNetworking.registerServer();
		CityCommand.register();
		ServerTickEvents.END_SERVER_TICK.register(FinanceManager::tick);
		LOGGER.info("City Life: Credits & Casino initialized (stage 1: economy)");
	
}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}