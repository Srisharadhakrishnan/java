
import java.util.Scanner;
public class add {
    public static void main(String[] arg){
        Scanner a=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = a.nextInt();

        System.out.print("Enter second number: ");
        int num2 = a.nextInt();

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);

        a.close();
    }
    }
    

