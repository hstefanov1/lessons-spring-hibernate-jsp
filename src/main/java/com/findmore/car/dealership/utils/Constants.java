package com.findmore.car.dealership.utils;

import java.text.SimpleDateFormat;

/**
 * Constants used on the application.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public final class Constants {

	private Constants() {
	}

	public static final SimpleDateFormat SDF_DATE = new SimpleDateFormat("dd/MM/yyyy");
	public static final SimpleDateFormat SDF_TIME = new SimpleDateFormat("HH:mm");
	public static final SimpleDateFormat SDF_DATETIME = new SimpleDateFormat("dd/MM/yyyy HH:mm");
}
