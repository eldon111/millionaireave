package com.emathias.millionaireave;

import org.springframework.stereotype.Component;

import java.text.DecimalFormat;

@Component
public class FormatUtils {

	private static DecimalFormat ucur = new DecimalFormat("$#,##0;- $#");
	private static DecimalFormat scur = new DecimalFormat("+ $#,##0;- $#");

	public FormatUtils() {}

	public static String currencyString(int amount) {
		if (amount == 0) { return "$0"; }
		return ucur.format(amount);
	}

	public static String signedCurrencyString(int amount) {
		if (amount == 0) { return "$0"; }
		return scur.format(amount);
	}

	public String cur(int amount) {
		return currencyString(amount);
	}

	public String scur(int amount) {
		return signedCurrencyString(amount);
	}
}
