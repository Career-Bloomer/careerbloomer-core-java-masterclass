public class StringPoolPractice {
    public static void main(String[] args) {
        String first = "Level";
        String second = new String("Level");
        String third = second.intern();
        String changed = first.concat(" 1");
        System.out.println(first == second);
        System.out.println(first.equals(second));
        System.out.println(first == third);
        System.out.println(first);
        System.out.println(changed);
    }
}
