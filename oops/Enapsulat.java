package oops;
class Human{
    int age;
    private String name;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}

public class Enapsulat {
    public static void main(String[] args) {
        Human obj=new Human();
        obj.age=11;
        obj.setName("Raghu raja");
        System.out.println(obj.getName());
        
    }

}
