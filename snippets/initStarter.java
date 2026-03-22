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