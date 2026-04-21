import java.util.Scanner;

public class pass {
    public static void main(String[] arg){
Scanner a=new Scanner(System.in);
int z= a.nextInt();
int s=1234;
if(z==s){
    System.out.printf("password is correct");

}
else{
    System.out.printf("not correct");
}
a.close();
    }
    
}
