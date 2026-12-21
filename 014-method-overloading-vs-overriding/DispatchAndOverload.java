public class DispatchAndOverload {
    static class Parent {
        String show(Object value) { return "Parent Object"; }

        String show(String value) { return "Parent String"; }
    }

    static class Child extends Parent {
        @Override
        String show(Object value) { return "Child Object"; }

        @Override
        String show(String value) { return "Child String"; }
    }

    public static void main(String[] args) {
        Parent p = new Child();
        Object value = "Java";
        System.out.println(p.show(value));
        System.out.println(p.show("Java"));
    }
}
