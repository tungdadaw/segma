package com.citycredits.finance;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.nbt.NbtCompound;

public class PlayerFinanceData {
	public long cash;
	public long bank;
	public long debt;
	public int creditRating;   // 0..1000
	public int stars;          // 0..5
	public int overdueDays;
	public int district;       // 0 none, 1 slums, 2 middle, 3 rich
	public boolean started;
	public long interestTimer;

	public PlayerFinanceData() {
		this.creditRating = 300;
	
}

	public void writeBuf(PacketByteBuf buf) {
		buf.writeVarLong(cash);
		buf.writeVarLong(bank);
		buf.writeVarLong(debt);
		buf.writeVarInt(creditRating);
		buf.writeVarInt(stars);
		buf.writeVarInt(overdueDays);
		buf.writeVarInt(district);
		buf.writeBoolean(started);
		buf.writeVarLong(interestTimer);
	
}

	public NbtCompound writeNbt(NbtCompound nbt) {
		nbt.putLong("cash", cash);
		nbt.putLong("bank", bank);
		nbt.putLong("debt", debt);
		nbt.putInt("creditRating", creditRating);
		nbt.putInt("stars", stars);
		nbt.putInt("overdueDays", overdueDays);
		nbt.putInt("district", district);
		nbt.putBoolean("started", started);
		nbt.putLong("interestTimer", interestTimer);
		return nbt;
	
}

	public void readNbt(NbtCompound nbt) {
		cash = nbt.getLong("cash");
		bank = nbt.getLong("bank");
		debt = nbt.getLong("debt");
		creditRating = nbt.getInt("creditRating");
		stars = nbt.getInt("stars");
		overdueDays = nbt.getInt("overdueDays");
		district = nbt.getInt("district");
		started = nbt.getBoolean("started");
		interestTimer = nbt.getLong("interestTimer");
	
}
}