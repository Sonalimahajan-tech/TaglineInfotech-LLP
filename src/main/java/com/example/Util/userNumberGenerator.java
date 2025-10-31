package com.example.Util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class userNumberGenerator {

	public static String numberGenerator() {

		// local date time api
		LocalDateTime ldt = LocalDateTime.now();

		DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("yyMMDD");

		String pattern = ldt.format(ofPattern);

		// generate random userno
		// random is the class to generate random int no.
		Random random = new Random();

		int fourDigitNumber = random.nextInt(9999) + 1000;

		System.out.println(fourDigitNumber);

		// concatination= constant + No
		String un = pattern + fourDigitNumber;

		return un;
	}

	
}
