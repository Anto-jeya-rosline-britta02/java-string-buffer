package StringBuffer;

/*public class Name {
    public static void main(String[] args) {
        String name ="Anto Jeya Rosline Britta";
        String first ="Britta";
        String second ="Rosline";

        System.out.println("My Name : " + name.length());
        System.out.println("length:" + name.charAt(10));
        System.out.println("Uppercase : " + name.toUpperCase());
        System.out.println("Lowercase :" + name.toLowerCase());
        System.out.println(second.concat(first));
    }
}
*/
public class Name{
    public static void main(String[] args) {
       String a= "BRITTA";
       String b ="britta";
       System.out.println(a.equalsIgnoreCase(b));
       System.out.println(a.contains("BRITTA")); 
       System.out.println(a.replace('A','O'));
    }
}