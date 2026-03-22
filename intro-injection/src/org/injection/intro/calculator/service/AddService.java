package org.injection.intro.calculator.service;

import org.injection.intro.metadata.annotations.Dependency;
import org.injection.intro.metadata.annotations.Inject;

@Dependency
public class AddService {

	@Inject
	private ReaderService readerService;

	public int add() {
		System.out.println("\n*** ADD ***");
		return this.readerService.readNumber("Number 1:") + this.readerService.readNumber("Number 2:");
	}
}
