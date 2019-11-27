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