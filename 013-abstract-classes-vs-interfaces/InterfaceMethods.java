public class InterfaceMethods {
    interface Formatter {
        String format(String value);

        default String label() {
            return prefix() + " formatter";
        }

        static String version() { return "v1"; }

        private String prefix() { return "Text"; }
    }

    static class UpperCase implements Formatter {
        public String format(String value) {
            return value.toUpperCase(java.util.Locale.ROOT);
        }
    }

    public static void main(String[] args) {
        Formatter f = new UpperCase();
        System.out.println(f.label());
        System.out.println(f.format("java"));
        System.out.println(Formatter.version());
    }
}
