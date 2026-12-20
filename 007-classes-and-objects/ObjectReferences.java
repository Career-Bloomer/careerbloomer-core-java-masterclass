public class ObjectReferences {
    int stock;

    public static void main(String[] args) {
        ObjectReferences original = new ObjectReferences();
        original.stock = 12;
        ObjectReferences alias = original;
        alias.stock = 20;

        System.out.println("Original: " + original.stock);
        System.out.println("Same object: " + (alias == original));
    }
}
