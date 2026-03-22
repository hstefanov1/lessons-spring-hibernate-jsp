package org.injection.intro.calculator;

import org.injection.intro.calculator.service.AddService;
import org.injection.intro.calculator.service.ReaderService;
import org.injection.intro.calculator.service.SubtractService;
import org.injection.intro.metadata.annotations.Dependency;
import org.injection.intro.metadata.annotations.Inject;
import org.injection.intro.metadata.annotations.Starter;

@Starter(methodName = "menu")
@Dependency
public class Calculator {

	@Inject
	private AddService addService;

	@Inject
	private SubtractService subtractService;

	@Inject
	private ReaderService readerService;

	public void menu() {
		int option = 1;
		while (option != 0) {
			System.out.println("*** MAIN ***");
			System.out.println("1 - Add");
			System.out.println("2 - Subtract");
			System.out.println("0 - EXIT\n");
			option = this.readerService.readNumber("Option:");

			// Option execute
			Integer result = null;
			switch (option) {
			case 1:
				result = this.addService.add();
				break;
			case 2:
				result = this.subtractService.subtract();
				break;
			default:
				break;
			}

			// Show result to user
			if (result != null) {
				System.out.println("\nResult = " + result);
				this.readerService.pressAnyKeyToContinue();
			}

			// Write menu again or quit
			if (option == 0) {
				System.out.println("\nFinished!");
			} else {
				System.out.println("\n\n\n");
			}
		}
	}
}
