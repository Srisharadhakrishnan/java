import java.util.Scanner;

public class ternary {
    public static void main(String[] args){
        Scanner a=new Scanner(System.in);
        int num=a.nextInt();
        String result=(num>0)?("active"):(num<0)?("not"):("zero");
        System.out.println(result);
       a.close();
    }
}
