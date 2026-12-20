public class StockAllocationLab {
    public static void main(String[] args) {
        int stock = 7;
        int[] requests = {2, 4, 3};
        boolean active = true;
        for (int quantity : requests) {
            if (active && quantity > 0 && quantity <= stock) {
                stock -= quantity;
                System.out.println("Accepted, remaining " + stock);
            } else {
                System.out.println("Rejected, remaining " + stock);
            }
        }
    }
}
