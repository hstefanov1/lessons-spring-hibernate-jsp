package com.findmore.car.dealership.exception;

/**
 * This exception class is responsible for controlled errors on Service layer.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public class ServiceException extends Exception {

	private static final long serialVersionUID = 1L;

	public ServiceException(String message) {
		super(message);
	}
}
