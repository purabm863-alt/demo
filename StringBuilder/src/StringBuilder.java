public class StringBuilder {
    public static void main(String[] args) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("java programming");
        System.out.println(sb.length());
        System.out.println(sb+"java programming");
        System.out.println(sb.insert(6, " java"));
        System.out.println(sb.reverse());
        System.out.println(sb.reverse().length());
    }
}
        
        