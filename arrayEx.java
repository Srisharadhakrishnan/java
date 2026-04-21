import java.util.Scanner;
public class arrayEx {
    public static void main(String[] args){
        Scanner a=new Scanner(System.in);
        int n=a.nextInt();
        int arr[]=new int[n];
        try{
        for(int i=0;i<n;i++){
            arr[i]=a.nextInt();
        }
    }
    catch(Exception e){
        System.out.println("give n num of input");
    }
    }
}
