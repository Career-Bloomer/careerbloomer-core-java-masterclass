public class ValidatedStock {
    private int stock = 12;

    public int getStock() {
        return stock;
    }

    public boolean setStock(int value) {
        if (value < 0) {
            return false;
        }
        stock = value;
        return true;
    }

    public static void main(String[] args) {
        ValidatedStock item = new ValidatedStock();
        System.out.println(item.setStock(-5));
        System.out.println(item.getStock());
        System.out.println(item.setStock(20));
        System.out.println(item.getStock());
    }
}
