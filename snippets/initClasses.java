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