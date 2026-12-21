public class TextPractice {
    public static void main(String[] args) {
        String[] products = {"Pen", "Book", "Bag"};
        StringBuilder report = new StringBuilder("Items: ");
        for (int i = 0; i < products.length; i++) {
            if (i > 0) {
                report.append(" | ");
            }
            report.append(products[i]);
        }
        String finished = report.toString();
        report.append("!");
        System.out.println(finished);
        System.out.println(report);
    }
}
