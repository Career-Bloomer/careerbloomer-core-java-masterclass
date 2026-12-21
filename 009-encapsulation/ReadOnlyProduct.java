public class ReadOnlyProduct {
    private final String code;

    ReadOnlyProduct(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static void main(String[] args) {
        ReadOnlyProduct item = new ReadOnlyProduct("P101");
        System.out.println(item.getCode());
    }
}
