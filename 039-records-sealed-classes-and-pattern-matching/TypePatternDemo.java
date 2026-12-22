public class TypePatternDemo {
    public static void main(String[] args) throws Exception {
        Object value = "Java";
        if (value instanceof String text) {
            System.out.println(text.length());
        }
        Object number = 21;
        System.out.println(number instanceof String);
    }
}
