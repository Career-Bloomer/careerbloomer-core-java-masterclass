public class ReferenceTypesDemo {
    public static void main(String[] args) {
        int original = 3;
        int copy = original;
        copy = 5;
        String product = "Notebook";
        String alias = product;
        System.out.println(original);
        System.out.println(copy);
        System.out.println(product);
        System.out.println(alias);
    }
}
