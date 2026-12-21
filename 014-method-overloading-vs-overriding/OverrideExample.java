public class OverrideExample {
    static class Message {
        String text() { return "General"; }
    }

    static class Email extends Message {
        @Override
        String text() { return "Email"; }
    }

    public static void main(String[] args) {
        Message first = new Message();
        Message second = new Email();
        System.out.println(first.text());
        System.out.println(second.text());
    }
}
