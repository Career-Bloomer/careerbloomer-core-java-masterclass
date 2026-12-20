public class BoundsDemo {
    public static void main(String[] args) {
        int[] stock = {12, 8, 15, 4};
        try {
            System.out.println(stock[stock.length]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Invalid index: " + stock.length);
        }
        int[] empty = {};
        System.out.println("Empty length: " + empty.length);
        if (stock.length > 0) {
            System.out.println("Safe last: " + stock[stock.length - 1]);
        }
    }
}
