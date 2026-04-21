public class objpara {
    int a,b;
    objpara(int x,int y){
        a=x;
        b=y;}
        void sum(objpara A1){
            int sum1=A1.a+A1.b;
            System.out.println("Sum of a and b : "+sum1);
    }
    
}
public class B{
    public static void main(String[] args){
        objpara A=new objpara(5,8);
        A.sum(A);
    }
}
