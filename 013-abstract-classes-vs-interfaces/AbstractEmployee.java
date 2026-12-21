public class AbstractEmployee {
    static abstract class Employee {
        private final String name;

        Employee(String name) { this.name = name; }

        String name() { return name; }

        abstract int monthlyPay();
    }

    static class Salaried extends Employee {
        Salaried(String name) { super(name); }

        @Override
        int monthlyPay() { return 3000; }
    }

    public static void main(String[] args) {
        Employee worker = new Salaried("Asha");
        System.out.println(worker.name());
        System.out.println(worker.monthlyPay());
    }
}
