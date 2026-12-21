public class NotificationPractice {
    static class Notification {
        void send() { System.out.println("General"); }
    }

    static class Email extends Notification {
        @Override
        void send() { System.out.println("Email sent"); }
    }

    static class Sms extends Notification {
        @Override
        void send() { System.out.println("SMS sent"); }
    }

    public static void main(String[] args) {
        Notification[] list = {new Email(), new Sms()};
        for (Notification item : list) {
            item.send();
        }
    }
}
