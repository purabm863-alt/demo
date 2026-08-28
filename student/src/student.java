import java.util.HashMap;
import java.util.Map;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Marks: " + marks;
    }

    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Purab", 75);

        // Use StringBuffer to build a string
        StringBuffer sb = new StringBuffer();
        sb.append("Marks: ").append(map.get("Purab"));

        System.out.println(sb.toString());
    }
}
