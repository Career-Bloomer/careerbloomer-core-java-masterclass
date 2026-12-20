public class Product {
    String name;
    int stock;

    public static void main(String[] args) {
        Product pen = new Product();
        pen.name = "Pen";
        pen.stock = 12;

        Product book = new Product();
        book.name = "Book";
        book.stock = 8;

        System.out.println(pen.name + ": " + pen.stock);
        System.out.println(book.name + ": " + book.stock);
    }
}
