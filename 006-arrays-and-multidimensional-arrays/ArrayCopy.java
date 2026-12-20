public class ArrayCopy {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};
        int[] alias = original;
        alias[0] = 99;
        System.out.println("Original: " + original[0]);
        int[] copy = original.clone();
        copy[0] = 50;
        System.out.println("Original: " + original[0]);
        System.out.println("Copy: " + copy[0]);
    }
}
