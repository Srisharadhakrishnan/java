import java.util.Scanner;
public class ariEx {
    public static void main(String[] args){
        Scanner a= new Scanner(System.in);
        int z=a.nextInt();
        int y=a.nextInt();
        try{
            System.out.println(z/y);
        }
        catch(ArithmeticException e){
            System.out.println("can't divide by zero");
        }
        System.out.println("srisha");
    }
    
}
