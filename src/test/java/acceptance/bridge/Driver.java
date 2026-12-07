package acceptance.bridge;

/**
 * Chooses which bridge object is handed to the tests. The choice is made in the run
 * environment, not in the test code:
 *
 *   java -Dbridge.real=com.college.projects.RealBridge ...   -> proxy forwards to the real system
 *   (no property)                                           -> proxy works as a stub
 *
 * The real bridge class is loaded by name, so neither the tests nor this class need to be
 * changed or recompiled when it becomes available; it only has to be on the classpath.
 */
public final class Driver {

    public static final String REAL_BRIDGE_PROPERTY = "bridge.real";

    private Driver() { }

    public static ProjectSystemBridge getBridge() {
        ProxyBridge proxy = new ProxyBridge();
        String realClassName = System.getProperty(REAL_BRIDGE_PROPERTY);
        if (realClassName == null || realClassName.trim().isEmpty()) {
            realClassName = System.getenv("BRIDGE_REAL");
        }
        if (realClassName != null && !realClassName.trim().isEmpty()) {
            try {
                Object real = Class.forName(realClassName.trim()).getDeclaredConstructor().newInstance();
                proxy.setRealBridge((ProjectSystemBridge) real);
            } catch (ReflectiveOperationException | ClassCastException e) {
                throw new IllegalStateException("Cannot create real bridge '" + realClassName + "'", e);
            }
        }
        return proxy;
    }
}
