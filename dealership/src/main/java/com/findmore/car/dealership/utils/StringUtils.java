package com.findmore.car.dealership.utils;

/**
 * Useful string methods.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public final class StringUtils {

	// To avoid instantiate the class
	private StringUtils() {
	}

	/**
	 * Check if a string is null or empty.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public static boolean isEmpty(final String string) {
		return string == null || string.trim().isEmpty();
	}

	/**
	 * This method will substring a string if size is bigger than the MAX_SIZE.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public static String fixedSize(String string, int maxSize) {
		if (maxSize < 0) {
			maxSize = 0;
		}

		if (!isEmpty(string)) {
			string = string.trim();
			if (string.length() > maxSize) {
				string = string.substring(0, maxSize);
			}
		}
		return string;
	}
}
