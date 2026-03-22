package com.findmore.car.dealership.exception;

/**
 * This exception class is responsible for controlled errors on Repository
 * layer.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public class RepositoryException extends ServiceException {

	private static final long serialVersionUID = 1L;

	public RepositoryException(String message) {
		super(message);
	}

}
