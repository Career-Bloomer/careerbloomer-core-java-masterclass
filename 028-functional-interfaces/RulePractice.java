public class RulePractice {
    public static void main(String[] args) throws Exception {
        PriceRule bulk = amount -> amount >= 100 ? amount - 10 : amount;
        System.out.println(bulk.apply(120));
        System.out.println(bulk.apply(80));
    }
    @FunctionalInterface
    interface PriceRule {
        int apply(int amount);
    }
}
