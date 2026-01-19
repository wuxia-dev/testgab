package com.cartrawler.assessment.car;

public enum SippGroup {
	MINI, ECONOMY, COMPACT, OTHER;

	public static SippGroup fromSipp(String s) {
		if (s == null || s.isEmpty())
			return OTHER;
		switch (s.charAt(0)) {
		case 'M':
			return MINI;
		case 'E':
			return ECONOMY;
		case 'C':
			return COMPACT;
		default:
			return OTHER;
		}
	}
}
