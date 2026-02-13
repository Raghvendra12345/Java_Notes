package oops;

class Calculator{
    
    public int add(int n1,int n2){
        int sum=n1+n2;
        return sum;
    }
}
public class classobj {
    
    public static void main(String[] args) {
        int num1=5;int num2=5;
        Calculator calc=new Calculator();
        int res=calc.add(num1,num2);
        System.out.println(res);
    }
}

// class college{
//     public void musicplaying(){
//         System.out.println("Music Playing");
//     }
//     public String stationary(int cost){
//         if(cost>10){
//            return "Pen";
//         }
//         else{
//             return "Nothing";
//         }

//     }
// }
// public class classobj{
//     public static void main(String[] args) {
//        college objj=new college();

//        objj.musicplaying();
//        String str=objj.stationary(11);
//        System.out.println(str);
//     }
// }