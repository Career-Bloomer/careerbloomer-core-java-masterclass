public class MemoryPractice {
    public static void main(String[] args) throws Exception {
        int[] values = new int[4];
        int[] alias = values;
        values = null;
        System.out.println(alias.length);
        Runtime runtime = Runtime.getRuntime();
        System.out.println(runtime.totalMemory() > 0);
    }
}
