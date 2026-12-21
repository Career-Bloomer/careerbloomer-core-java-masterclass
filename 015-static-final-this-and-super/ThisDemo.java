public class ThisDemo {
    private String name;
    private int stock;

    ThisDemo(String name) {
        this(name, 0);
    }

    ThisDemo(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    void show() {
        System.out.println(this.name + ": " + this.stock);
    }

    public static void main(String[] args) {
        new ThisDemo("Pen").show();
        new ThisDemo("Book", 8).show();
    }
}
