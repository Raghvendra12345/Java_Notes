package oops;

class Mobile{

    //static keyword change all the brand name imposed by the name given to it
    //eg:below given obj1.brand will change brand name of obj1 as well as obj2
    // static String brand;

    static String brand;
    int model;
    int price;

    public void show(){
        System.out.println(brand + ":" + model + ":" +price);
    }

    public static void show1(Mobile obj){
        System.out.println(brand + ":" + obj.model + ":" +obj.price);
    }

}


public class Staticmethod3 {
    public static void main(String[] args) {
        Mobile obj1=new Mobile();
        obj1.brand="Iphone";
        obj1.model=15;
        obj1.price=80_00_0;

        Mobile obj2=new Mobile();
        obj2.brand="Samsung";
        obj2.model=20;
        obj2.price=90_00_0;
         

        // used for static keyword example
        // obj1.brand="oneplus";

        obj1.show();
        obj2.show();

        Mobile.show1(obj1);

    }
}
