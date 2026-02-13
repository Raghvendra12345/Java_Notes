
//try and catch and finally exception
// class exceptionhand{
//     public static void main(String[] args) {
//         System.out.println("hello");
//         int a[]=new int[5];
        
//         try{
//             System.out.println(a[9]);
//         }
//        catch(ArrayIndexOutOfBoundsException e){
//         System.out.println("Error is present");
//        }
//        finally{
//         System.out.println("I will run always");
//        }
//     }
// }

//try and catch using array
// class exceptionhand{
//    public static void gre(String[] args){
//     int a[]={1,2,3};
//     try{
//      System.out.println(a[10]);
//     }
//     catch(ArrayIndexOutOfBoundsException e){
//         System.out.println("Errro found");
//     }
//    }


//     public static void main(String[] args) {
//         gre(args);
//     }
// }

// throw exception
class exceptionhand{
   static void gre(int age){
    if(age<18){
     throw new ArithmeticException("Access Denied");
   }
   else{
    System.out.println("Access Granted");
   }
}


    public static void main(String[] args) {
        gre(20);
    }
}