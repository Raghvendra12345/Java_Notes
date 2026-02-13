class A{
    
        public A(){
            System.out.println("in a");
        }
        public A(int n){
            System.out.println("in a int");
        }
    
}
class B extends A{
     
        public B(){
            System.out.println("in B");
        }
        public B(int n){
            System.out.println("in B int");
        }
    
}

public class thisandsuper {
    public static void main(String[] args) {
        B obj=new B(8);
    }
}
