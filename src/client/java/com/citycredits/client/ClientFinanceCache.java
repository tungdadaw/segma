package com.citycredits.client;

import com.citycredits.finance.PlayerFinanceData;

public final class ClientFinanceCache {
	public static long cash;
	public static long bank;
	public static long debt;
	public static int creditRating;
	public static int stars;
	public static int overdueDays;
	public static int district;
	public static boolean started;

	private ClientFinanceCache() {}

	public static void apply(PlayerFinanceData d) {
		cash = d.cash;
		bank = d.bank;
		debt = d.debt;
		creditRating = d.creditRating;
		stars = d.stars;
		overdueDays = d.overdueDays;
		district = d.district;
		started = d.started;
	
}
}