public void menu() {
	int option = 1;
	while (option != 0) {
		System.out.println("*** MAIN ***");
		System.out.println("1 - Add");
		System.out.println("2 - Subtract");
		System.out.println("0 - EXIT\n");
		option = 0; // READ NUMBER FROM USER

		// Option execute
		Integer result = null;
		switch (option) {
		case 1:
			// ADD SERVICE
			break;
		case 2:
			// SUBTRACT SERVICE
			break;
		default:
			break;
		}

		// Show result to user
		if (result != null) {
			System.out.println("\nResult = " + result);
			// WAIT - Pressy any key to continue
		}

		// Write menu again or quit
		if (option == 0) {
			System.out.println("\nFinished!");
		} else {
			System.out.println("\n\n\n");
		}
	}
}