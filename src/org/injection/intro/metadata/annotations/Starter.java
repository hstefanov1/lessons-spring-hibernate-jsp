package org.injection.intro.metadata.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Starter {

	String name() default "";

	String methodName();
}