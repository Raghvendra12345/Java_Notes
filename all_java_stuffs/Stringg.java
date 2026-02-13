public class Stringg {
    public static void main(String[] args) {
        // String str=new String("ratalo");
        // System.out.println(str);
        // System.out.println(str.charAt(4));
        // System.out.println(str.concat("reddy"));

        // String namee="RAKA BABA";
        // String na2="RAKA BABA";
        // System.out.println(namee==na2);

        StringBuffer sb=new StringBuffer("Neonn");
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append("Radom");
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);

    }
}
