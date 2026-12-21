public class PublicStock {
    public int stock = 12;

    public static void main(String[] args) {
        PublicStock item = new PublicStock();
        item.stock = -5;
        System.out.println(item.stock);
    }
}
