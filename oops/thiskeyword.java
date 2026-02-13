package oops;

class student{
    int rollno;
    String name;
    float fee;

    student(int rollno,String name,float fee){
        this.rollno=rollno;
        this.name=name;
        this.fee=fee;

    }
    void display(){
        System.out.println(rollno+" "+name+" "+fee);
    }
}
class thiskeyword{
    public static void main(String[] args){
      student s1=new student(100,"Roger",70000f);
      student s2=new student(102,"Rongton",75000f);
      s1.display();
    s2.display();
    }

    //if local variable and instance variables are different so need of this keyword

}