import java.util.HashMap;

public class Basics {
    public static void main(String[] args) {

        int[] arr = {3, -2, 5, -1, 2, -3, 6, -2, 4};
        int k = 7;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);  // important

        int sum = 0, maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (map.containsKey(sum - k)) {
                maxLength = Math.max(maxLength, i - map.get(sum - k));
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length = " + maxLength);
    }
}