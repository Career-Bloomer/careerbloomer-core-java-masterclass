public class CommonMistakes {
    public static void main(String[] args) {
        int quantity = 3;
        int stock = 5;
        boolean active = false;
        // Assignment: =    Comparison: ==
        boolean correct = active && quantity <= stock;
        boolean wrong = active || quantity <= stock;
        System.out.println(correct); // false
        System.out.println(wrong);   // true

        // Incorrect: item < quantity misses item 3.
        for (int item = 1; item < quantity; item++) {
            System.out.println("Packing item " + item);
        }
    }
}
