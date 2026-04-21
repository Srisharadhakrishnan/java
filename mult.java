import java.util.Scanner;

public class mult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\"Enter price: \"");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total = price * quantity;

        String result = (total > 1000) ? "Yes" : "No";

        System.out.println("Total amount: " + total);
        System.out.println("Eligible for discount: " + result);

        sc.close();
    }
}

