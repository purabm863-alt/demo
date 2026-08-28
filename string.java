import java.util.ArrayList;
import java.util.List;

class ListExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("purab");
        list.add("vijju");
        list.add("poorvika");
        list.add("sai");

        System.out.println("Initial list: " + list);

        System.out.println("List of the students are: " + list);
        System.out.println("Access the index element (index 2): " + list.get(2));

        list.remove(3); // removes "sai"
        System.out.println("After removing the element: " + list);

        list.set(2, "vijay"); // replaces "poorvika" at index 2
        System.out.println("After setting the element: " + list);

        System.out.println("Size of the list: " + list.size());

        System.out.println("Iterating through list:");
        for (String s : list) {
            System.out.println(s);
        }

        list.clear();
        System.out.println("After clearing, size of the list: " + list.size());
    }
}
