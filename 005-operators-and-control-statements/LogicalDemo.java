public class LogicalDemo {
    public static void main(String[] args) {
        boolean active = true;
        int quantity = 3;
        int stock = 5;
        boolean accepted = active && quantity > 0
                                  && quantity <= stock;
        boolean unavailable = !active || stock == 0;
        System.out.println(accepted);    // true
        System.out.println(unavailable); // false
    }
}
