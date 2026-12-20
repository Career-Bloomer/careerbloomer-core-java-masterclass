public class ObjectArrayLab {
    String name;
    int stock;

    public static void main(String[] args) {
        ObjectArrayLab pen = new ObjectArrayLab();
        pen.name = "Pen";
        pen.stock = 12;
        ObjectArrayLab book = new ObjectArrayLab();
        book.name = "Book";
        book.stock = 8;

        ObjectArrayLab[] items = {pen, book};
        int total = 0;
        for (ObjectArrayLab item : items) {
            total += item.stock;
        }
        System.out.println("Total: " + total);
    }
}
