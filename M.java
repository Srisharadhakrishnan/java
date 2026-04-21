public class M {
    public static void main(String args[]){
        
        StringBuffer sb= new StringBuffer("java");
        System.out.println(sb.capacity());
        sb.append("java");
        System.out.println(sb);
        sb.insert(1,'k');
        System.out.println(sb);
        sb.delete(0,2);
    }
    
}
