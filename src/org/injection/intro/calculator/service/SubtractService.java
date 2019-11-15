package org.injection.intro.calculator.service;

import org.injection.intro.metadata.annotations.Dependency;
import org.injection.intro.metadata.annotations.Inject;

@Dependency
public class SubtractService {

	@Inject
	private ReaderService readerService;

	public int subtract() {
		System.out.println("\n*** SUBTRACT ***");
		return this.readerService.readNumber("Number 1:") - this.readerService.readNumber("Number 2:");
	}
}
