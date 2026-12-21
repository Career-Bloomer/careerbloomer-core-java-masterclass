public class BucketSpreadDemo {
    public static void main(String[] args) {
        int hash = 65537;
        int spread = hash ^ (hash >>> 16);
        int capacity = 16;
        System.out.println(spread);
        System.out.println((capacity - 1) & spread);
    }
}
