package org.injection.intro;

import org.injection.intro.calculator.Calculator;
import org.injection.intro.metadata.InjectRunner;

public class InjectionApplication {

	public static void main(String[] args) throws Exception {
		InjectRunner.run(Calculator.class);
	}
}