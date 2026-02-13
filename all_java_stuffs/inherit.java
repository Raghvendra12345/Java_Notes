class Caldi{
    public static int add(int a,int b) {
        int sum=a+b;
        return sum;
    }
    public static int sub(int a,int b) {
        int sum=a-b;
        return sum;
    }
}
class AdvCaldi extends Caldi{
    public static int multi(int a,int b) {
        int sum=a*b;
        return sum;
    }
    public static int div(int a,int b) {
        int sum=a/b;
        return sum;
    }
    public double poww(int i, int j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'poww'");
    }
}
class Scietific extends AdvCaldi{
    public static int modd(int a,int b) {
        int sum=a%b;
        return sum;
    }
    public double poww(int a,int b) {
        double sum=Math.pow(a,b);
        return sum;
    }
}
class inherit{
    // public static void main(String[] args){
    //     Caldi obj1=new Caldi();
    //     int r1=obj1.add(4,6);
    //     int r2=obj1.sub(14,6);
    //     System.out.println(r1);
    //     System.out.println(r2);
    // }
    public static void main(String[] args){
        Scietific obj1=new Scietific();
        int r1=obj1.add(4,6);
        int r2=obj1.sub(14,6);
        int r3=obj1.multi(4,6);
        int r4=obj1.div(15,3);
        double r5=obj1.poww(2,5);
        System.out.println(r1+" "+r2+" "+r3+" "+r4+" "+r5);
    }
}