private static String getName(String name, Class<?> clazz) {
	if (name == null || name.trim().isEmpty()) {
		name = clazz.getSimpleName();
	}
	return name;
}