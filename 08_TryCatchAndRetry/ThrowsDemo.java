import java.util.Scanner;

public class ThrowsDemo {
    private final Scanner scanner = new Scanner(System.in);

    public void getKey() {
        while (true) {
            System.out.print("Enter key: ");
            String key = scanner.nextLine();

            try {
                printDetails(key);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Try again.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo example = new ThrowsDemo();
        example.getKey();
    }
}
