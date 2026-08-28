public class kadanes {
    public static int kadane(int arr[]) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int loss = arr[0];
        int profit = arr[0];
        for (int i = 0; i < arr.length; i++) {
            loss = Math.max(arr[i],loss + arr[i]);
            profit = Math.max(profit, loss);
        }
        return profit;
    }

    public static void main(String[] args) {
        System.out.println(kadanes.kadane(new int[]{-2,3,-1,4,-5}));
    }
}
