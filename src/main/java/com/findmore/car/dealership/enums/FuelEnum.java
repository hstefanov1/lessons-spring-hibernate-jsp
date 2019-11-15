package com.findmore.car.dealership.enums;

/**
 * This class is enumerating all existing fuels for the system.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public enum FuelEnum {
	NONE("-"), DIESEL("Diesel"), GASOLINE_95("Gasoline 95"), GASOLINE_98("Gasoline 98"), HYBRID("Hybrid");

	private final String description;

	FuelEnum(String description) {
		this.description = description;
	}

	/**
	 * Returns the description for the fuel.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Try to find the {@link FuelEnum} by value.
	 * 
	 * @return null if not found.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public static final FuelEnum findByValue(final String value) {
		FuelEnum result = null;
		if (value != null) {
			try {
				result = FuelEnum.valueOf(value);
			} catch (Exception e) {
			}
		}
		return result;
	}
}
