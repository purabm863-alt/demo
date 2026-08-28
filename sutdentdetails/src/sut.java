import java.util.ArrayList;
import java.util.Collections;
 class StudentMarks {
    public static void main(String[] args) {

        // Create ArrayList with student marks
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(92);
        marks.add(78);
        marks.add(90);
        marks.add(65);
        marks.add(88);
        marks.add(76);

        System.out.println("Original Marks: " + marks);

        // Find highest and lowest marks
        int highest = Collections.max(marks);
        int lowest = Collections.min(marks);

        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        // Calculate average
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }

        double average = (double) sum / marks.size();
        System.out.println("Average Marks: " + average);

        // Find and display marks below 80
        ArrayList<Integer> below80 = new ArrayList<>();

        for (int mark : marks) {
            if (mark < 80) {
                below80.add(mark);
            }
        }

        System.out.println("Marks below 80: " + below80);

        // Remove marks below 80 from the original list
        marks.removeIf(mark -> mark < 80);

        System.out.println("Marks after removing below 80: " + marks);

        // Check whether 90 is present
        if (marks.contains(90)) {
            System.out.println("90 is present in the list.");
        } else {
            System.out.println("90 is not present in the list.");
        }
    }
}