public class NullReferenceDemo {
    int stock;

    public static void main(String[] args) {
        NullReferenceDemo item = null;
        if (item == null) {
            System.out.println("No object assigned");
        }
        item = new NullReferenceDemo();
        item.stock = 5;
        System.out.println("Stock: " + item.stock);
    }
}
