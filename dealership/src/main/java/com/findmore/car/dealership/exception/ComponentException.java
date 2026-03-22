package com.findmore.car.dealership.exception;

import java.util.ArrayList;
import java.util.List;

import com.findmore.car.dealership.utils.StringUtils;

/**
 * This exception class will show the error on the front end page (error.jsp) in
 * a beautiful way.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public class ComponentException extends ServiceException {

	private static final long serialVersionUID = 1L;

	private final List<String> errors = new ArrayList<>();

	public ComponentException(String title) {
		super(title);
	}

	/**
	 * Add a new error.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void addError(String error) {
		if (!StringUtils.isEmpty(error)) {
			this.errors.add(error);
		}
	}

	/**
	 * Return all existing errors.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<String> getErrors() {
		return errors;
	}

	@Override
	public String getMessage() {
		final StringBuilder sb = new StringBuilder(super.getMessage());
		for (int i = 0; i < errors.size(); i++) {
			if (i > 1) {
				sb.append(", ");
			}
			sb.append(errors.get(i));
		}
		return sb.toString();
	}

	public String getSuperMessage() {
		return super.getMessage();
	}

}
