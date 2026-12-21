public class OverloadedProduct {
    String name;
    int stock;

    OverloadedProduct() {
        this("Unknown", 0);
    }

    OverloadedProduct(String name) {
        this(name, 0);
    }

    OverloadedProduct(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    void show() {
        System.out.println(name + ": " + stock);
    }

    public static void main(String[] args) {
        new OverloadedProduct().show();
        new OverloadedProduct("Pen").show();
        new OverloadedProduct("Book", 8).show();
    }
}
