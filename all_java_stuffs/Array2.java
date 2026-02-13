
class Students{
    int rollno;
    String name;
    int marks;

}

public class Array2{
    
    // class Students{
    //     int rollno;
    //     String name;
    //     int marks;

    // }
    public static void main(String[] args){
        // Students Student=new Students();

        Students s1=new Students();
        s1.rollno=1;
        s1.name="Kerotin";
        s1.marks=90;

        Students s2=new Students();
        s2.rollno=2;
        s2.name="Camoli";
        s2.marks=95;

        Students s3=new Students();
        s3.rollno=3;
        s3.name="Zeuss";
        s3.marks=100;

        // System.out.println(s1.name);

        Students student[]=new Students[3];
        student[0]=s1;
        student[1]=s2;
        student[2]=s3;

        // for(int i=0;i<student.length;i++){
        //     System.out.println(student[i].name+":"+student[i].marks);
        // }

        for(Students stud:student){
            System.out.println(stud.name+":"+stud.marks);

        }



        System.out.println("Hello World is great");
    }
}