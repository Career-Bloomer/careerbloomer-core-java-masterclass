public class RecordDemo {
    public static void main(String[] args) throws Exception {
        Product a = new Product("Pen", 10);
        Product b = new Product("Pen", 10);
        System.out.println(a.name());
        System.out.println(a.equals(b));
    }
    record Product(String name, int price) {}
}
