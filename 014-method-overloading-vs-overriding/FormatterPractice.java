public class FormatterPractice {
    static class Formatter {
        String show(int value) { return "Number: " + value; }

        String show(String value) { return "Text: " + value; }
    }

    static class Special extends Formatter {
        @Override
        String show(int value) { return "Special: " + value; }
    }

    public static void main(String[] args) {
        Formatter f = new Special();
        System.out.println(f.show(10));
        System.out.println(f.show("Java"));
    }
}
