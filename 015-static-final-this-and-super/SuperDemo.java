public class SuperDemo {
    static class Parent {
        private final String id;

        Parent(String id) { this.id = id; }

        void show() { System.out.println("ID: " + id); }
    }

    static class Child extends Parent {
        Child(String id) { super(id); }

        @Override
        void show() {
            super.show();
            System.out.println("Child detail");
        }
    }

    public static void main(String[] args) {
        new Child("P101").show();
    }
}
