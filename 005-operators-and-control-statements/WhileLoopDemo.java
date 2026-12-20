public class WhileLoopDemo {
    public static void main(String[] args) {
        int quantity = 0;
        int item = 1;
        while (item <= quantity) {
            System.out.println("while: " + item);
            item++;
        }

        item = 1;
        do {
            System.out.println("do while: " + item);
            item++;
        } while (item <= quantity);
        // while: zero iterations; do while: one.
    }
}
