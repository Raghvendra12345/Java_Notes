package oops;

class Huma{
    private int age=40;
    private String name="jeketsu";

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
}

public class Gett{
    public static void main(String[] args) {
        Huma obj=new Huma();
        System.out.println(obj.getName()+":"+obj.getAge());
        
    }
}
