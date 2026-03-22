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