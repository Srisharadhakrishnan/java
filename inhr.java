class A{
    void m1(){
        System.out.println("java");
    }
}
class B extends A{

void m2(){
    System.out.println("A");
}
}

public class inhr {
    public static void main(String[] args){
        B b1=new B();
        b1.m1();
        b1.m2();
    }
}
