import java.util.*;

public class Q3ClosestMinDistance {

    /**
     * Finds the distance between two closest minimum values in the array.
     */
    public static int closestMinDistance(int[] arr) {
        int min = Arrays.stream(arr).min().getAsInt();
        int prevIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == min) {
                if (prevIndex != -1) {
                    minDistance = Math.min(minDistance, i - prevIndex);
                }
                prevIndex = i;
            }
        }
        return minDistance;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5, 2};
        System.out.println("Result: " + closestMinDistance(arr));
        // Expected: 3
    }
}
