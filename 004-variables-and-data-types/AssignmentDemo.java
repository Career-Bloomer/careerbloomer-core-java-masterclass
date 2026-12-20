public class AssignmentDemo {
    public static void main(String[] args) {
        int quantity = 3;
        double unitPrice = 12.5;
        double total = quantity * unitPrice;
        System.out.println("Before: " + total);
        quantity = 4;
        System.out.println("After quantity = 4: " + total);
        total = quantity * unitPrice;
        System.out.println("After recalculation: " + total);
    }
}
