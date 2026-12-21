public class FieldVsMethod {
    static class Parent {
        String label = "Parent field";
        String label() { return "Parent method"; }
    }

    static class Child extends Parent {
        String label = "Child field";

        @Override
        String label() { return "Child method"; }
    }

    public static void main(String[] args) {
        Parent value = new Child();
        System.out.println(value.label);
        System.out.println(value.label());
    }
}
