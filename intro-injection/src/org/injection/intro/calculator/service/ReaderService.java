package org.injection.intro.calculator.service;

import java.util.Scanner;

import org.injection.intro.metadata.annotations.Dependency;

@Dependency
public class ReaderService {

	private final Scanner reader = new Scanner(System.in);

	public int readNumber(String msg) {
		Integer num = null;
		while (num == null) {
			try {
				System.out.print(msg + " ");
				num = this.reader.nextInt();
			} catch (Exception e) {
				this.reader.next();
			}
		}
		return num;
	}

	public void pressAnyKeyToContinue() {
		System.out.println("\nPress Enter key to continue...");
		try {
			System.in.read();
		} catch (Exception e) {
		}
	}
}
