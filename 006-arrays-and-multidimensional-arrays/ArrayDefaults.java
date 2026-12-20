public class ArrayDefaults {
    public static void main(String[] args) {
        int[] counts = new int[3];
        boolean[] flags = new boolean[2];
        String[] names = new String[2];
        System.out.println(counts[0]);
        System.out.println(flags[0]);
        System.out.println(names[0]);
        counts[1] = 7;
        System.out.println(counts[1]);
    }
}
