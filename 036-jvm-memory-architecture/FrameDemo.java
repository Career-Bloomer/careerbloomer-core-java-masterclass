public class FrameDemo {
    public static void main(String[] args) throws Exception {
        int value = 5;
        System.out.println(square(value));
        System.out.println(value);
    }
    static int square(int input) {
        int result = input * input;
        return result;
    }
}
