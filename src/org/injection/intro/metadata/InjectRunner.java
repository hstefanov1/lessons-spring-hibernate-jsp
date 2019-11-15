package org.injection.intro.metadata;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.injection.intro.metadata.annotations.Dependency;
import org.injection.intro.metadata.annotations.Inject;
import org.injection.intro.metadata.annotations.Starter;

public class InjectRunner {

	private static String getName(String name, Class<?> clazz) {
		if (name == null || name.trim().isEmpty()) {
			name = clazz.getSimpleName();
		}
		return name;
	}

	private static List<Class<?>> getClasses(final String pkg) throws Exception {
		final List<Class<?>> classes = new ArrayList<>();

		// Get directory
		File directory = null;
		try {
			final Thread t = Thread.currentThread();
			final ClassLoader cl = t.getContextClassLoader();
			directory = new File(cl.getResource(pkg.replace('.', '/')).getFile());
		} catch (Exception x) {
			throw new ClassNotFoundException(pkg + " is not a valid package");
		}

		if (directory.isDirectory()) {
			final File[] files = directory.listFiles();
			if (files != null) {
				final String extClass = ".class";

				String pkgPath;
				File f;
				for (int i = 0; i < files.length; i++) {
					f = files[i];
					pkgPath = pkg + "." + f.getName().replace(extClass, "");
					if (f.isFile() && f.getName().endsWith(extClass)) {
						classes.add(Class.forName(pkgPath));
					} else if (f.isDirectory()) {
						classes.addAll(getClasses(pkgPath)); // Get sub packages
					}
				}
			}
		}

		return classes;
	}

	private static Map<String, Object> initializer(List<Class<?>> classes) throws Exception {
		final Map<String, Object> dependencies = new HashMap<>();
		for (Class<?> clazz : classes) {
			final Dependency d = clazz.getDeclaredAnnotation(Dependency.class);
			if (d != null) {
				final String identifier = getName(d.name(), clazz);
				if (dependencies.containsKey(identifier)) {
					throw new ClassNotFoundException("More than one dependency found with the name " + identifier);
				}
				dependencies.put(identifier, clazz.newInstance());
			}
		}
		return dependencies;
	}

	private static Map<String, Object> injector(Map<String, Object> dependencies) throws Exception {
		for (final Entry<String, Object> entry : dependencies.entrySet()) {
			final Object instance = entry.getValue();
			final Class<?> clazz = instance.getClass();

			// Find variables
			for (Field field : clazz.getDeclaredFields()) {
				final Inject i = field.getDeclaredAnnotation(Inject.class);
				if (i != null) {
					final String identifier = getName(i.name(), field.getType());
					final Object value = dependencies.get(identifier);
					if (value == null) {
						throw new ClassNotFoundException("Dependency can not be injected on " + field.getName());
					}
					field.setAccessible(true);
					field.set(instance, value);
				}
			}

		}
		return dependencies;
	}

	private static void starter(Class<?> starter, Map<String, Object> dependencies) throws Exception {
		final Starter s = starter.getDeclaredAnnotation(Starter.class);
		if (s == null) {
			throw new ClassNotFoundException("Annotation Starter not found in " + starter.getName());
		}
		final String methodName = s.methodName().trim();
		if (methodName.isEmpty()) {
			throw new ClassNotFoundException("MethodName must not be empty");
		}

		// Try to find starter in dependencies
		Object instance = dependencies.get(getName(s.name(), starter));
		if (instance == null) {
			instance = starter.newInstance();
		}

		// Find method and call it
		starter.getMethod(methodName).invoke(instance);
	}

	public static void run(Class<?> starter) throws Exception {
		final String pkg = starter.getPackage().getName();
		final List<Class<?>> classes = getClasses(pkg);
		if (classes.isEmpty()) {
			throw new ClassNotFoundException("There are no classes in " + pkg);
		}

		starter(starter, injector(initializer(classes)));
	}
}
