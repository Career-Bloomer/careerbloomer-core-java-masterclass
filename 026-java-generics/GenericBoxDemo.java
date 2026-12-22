public class GenericBoxDemo {
    public static void main(String[] args) throws Exception {
        Box<String> name = new Box<>("Pen");
        Box<Integer> count = new Box<>(3);
        System.out.println(name.value());
        System.out.println(count.value() + 1);
    }
    record Box<T>(T value) {}
}
