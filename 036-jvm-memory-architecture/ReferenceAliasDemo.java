public class ReferenceAliasDemo {
    public static void main(String[] args) throws Exception {
        int[] first = {10, 20};
        int[] second = first;
        second[0] = 99;
        System.out.println(first[0]);
        System.out.println(first == second);
    }
}
