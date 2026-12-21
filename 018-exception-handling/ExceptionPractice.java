public class ExceptionPractice {
    public static void main(String[] args) {
        String[] inputs = {"12", "bad", "-4"};
        for (String input : inputs) {
            try {
                int quantity = Integer.parseInt(input);
                if (quantity <= 0) {
                    throw new IllegalArgumentException("Positive quantity required");
                }
                System.out.println("Accepted: " + quantity);
            } catch (NumberFormatException e) {
                System.out.println("Not a number");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Done");
    }
}
