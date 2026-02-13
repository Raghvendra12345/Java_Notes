// class Humano{
//     int age;
//     private String name;
    
//     //constructor
//     public Humano(){
//     //   System.out.println("In constructor");  
//     age=20;
//     name="Garry";
//     }

//     public String getName(){
//         return name;
//     }
//     public void setName(String name){
//         this.name=name;
//     }
// }

// public class pra {
//     public static void main(String[] args) {
//         Humano obj=new Humano();
//         System.out.println(obj.getName()+": "+obj.age);
//         obj.age=11;
//         obj.setName("Raghu raja");
//         // System.out.println(obj.getName()+": "+obj.age);
//     }

// }


class Humano{
    int age;
    private String name;
    
    //constructor
    public Humano(){
    //   System.out.println("In constructor");  
    age=20;
    name="Garry";
    }
    public Humano(int a,String n){
        age=a;
        name=n;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}

public class pra {
    public static void main(String[] args) {
        Humano obj=new Humano();
        Humano obj1=new Humano(15,"Johnson");
        System.out.println(obj.getName()+": "+obj.age);
        System.out.println(obj1.getName()+": "+obj1.age);
        obj.age=11;
        obj.setName("Raghu raja");
        // System.out.println(obj.getName()+": "+obj.age);
    }

}
