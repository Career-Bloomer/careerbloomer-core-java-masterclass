public class StaticHiding {
    static class Parent {
        static String type() { return "Parent"; }
    }

    static class Child extends Parent {
        static String type() { return "Child"; }
    }

    public static void main(String[] args) {
        Parent value = new Child();
        // Demonstration only: prefer Parent.type() for static calls.
        System.out.println(value.type());
        System.out.println(Child.type());
    }
}
