public class Stringmethod {
    public static void main(String[] args){
        String a = "hello java";
        String b = "hello java";
        System.out.println(a.length());
        System.out.println(a.charAt(3));
        System.out.println(b.indexOf('o'));
        System.out.println(a+"c");
        System.out.println(a.replace("hello"," hi"));
        System.out.println(a.replace("o","a"));
    }
}