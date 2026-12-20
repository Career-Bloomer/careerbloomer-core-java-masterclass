public class ArraySearch {
    public static void main(String[] args) {
        String[] products = {"Pen", "Book", "Bag"};
        String target = "Book";
        int found = -1;
        for (int i = 0; i < products.length; i++) {
            if (products[i].equals(target)) {
                found = i;
                break;
            }
        }
        System.out.println("Found at: " + found);
    }
}
