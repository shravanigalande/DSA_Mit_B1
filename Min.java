import java.util.HashMap;

public class Min {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int k = 6;

        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        map.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (map.containsKey(sum - k)) {
                int len = i - map.get(sum - k);
                minLen = Math.min(minLen, len);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        if (minLen == Integer.MAX_VALUE)
            System.out.println("Minimum Subarray Length = 0");
        else
            System.out.println("Minimum Subarray Length = " + minLen);
    }
}