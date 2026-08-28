public class Main {
    static String[] food = {"dal ", "chawal ", "roti "};
    static int[] calories = {150, 240, 30};
    static int caloriesLimit = 200;
    static void combineFoodCal(int index, String currentPlate, int currentCalories) {
        if (currentCalories > caloriesLimit) {
            return;
        }
        if (index == food.length) {
            System.out.println(currentPlate + " = " + currentCalories + " calories");
            return;
        }
        combineFoodCal(
                index + 1,
                currentPlate + food[index],
                currentCalories + calories[index]
        );

        combineFoodCal(
                index + 1,
                currentPlate,
                currentCalories
        );
    }
    public static void main(String[] args) {
        combineFoodCal(0, "", 0);
    }
}