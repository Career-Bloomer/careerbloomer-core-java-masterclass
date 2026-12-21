import java.util.Scanner;

public class ResourceDemo {
    public static void main(String[] args) {
        try (Scanner input = new Scanner("10 20")) {
            int first = input.nextInt();
            int second = input.nextInt();
            System.out.println(first + second);
        }
        System.out.println("Resource scope ended");
    }
}
