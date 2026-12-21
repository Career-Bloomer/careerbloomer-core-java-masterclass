public class ProductConstructor {
    String name;
    int stock;

    ProductConstructor(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public static void main(String[] args) {
        ProductConstructor pen = new ProductConstructor("Pen", 12);
        ProductConstructor book = new ProductConstructor("Book", 8);
        System.out.println(pen.name + ": " + pen.stock);
        System.out.println(book.name + ": " + book.stock);
    }
}
