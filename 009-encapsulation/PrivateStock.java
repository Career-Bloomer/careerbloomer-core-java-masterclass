public class PrivateStock {
    private int stock;

    PrivateStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Negative stock");
        }
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public static void main(String[] args) {
        PrivateStock item = new PrivateStock(12);
        System.out.println(item.getStock());
    }
}
