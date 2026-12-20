public class ArrayBasics {
    public static void main(String[] args) {
        int[] stock = {12, 8, 15, 4};
        System.out.println("First: " + stock[0]);
        System.out.println("Last: " + stock[stock.length - 1]);
        stock[1] = 10;
        System.out.println("Updated: " + stock[1]);
        System.out.println("Length: " + stock.length);
    }
}
