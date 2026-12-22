public class RetentionDemo {
    public static void main(String[] args) throws Exception {
        Object item = new Object();
        Object alias = item;
        item = null;
        System.out.println(alias != null);
    }
}
