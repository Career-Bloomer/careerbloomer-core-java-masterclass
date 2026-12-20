public class JaggedArrayDemo {
    public static void main(String[] args) {
        int[][] bins = {{4, 6}, {9}, {2, 3, 5}};
        for (int row = 0; row < bins.length; row++) {
            System.out.println("Row " + row + " length: " + bins[row].length);
            for (int value : bins[row]) {
                System.out.println(value);
            }
        }
    }
}
