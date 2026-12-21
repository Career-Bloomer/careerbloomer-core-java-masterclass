public class BuilderWorkflow {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Order");
        text.append(" 42");
        text.insert(0, "#");
        text.replace(0, 1, "ID: ");
        System.out.println(text.toString());
    }
}
