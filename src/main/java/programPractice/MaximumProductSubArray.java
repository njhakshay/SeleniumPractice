package programPractice;

public class MaximumProductSubArray {
    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4};

        if (arr.length == 0) {
            System.out.println(0);
            return;
        }

        int prevMax = arr[0];
        int prevMin = arr[0];
        int globalMax = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int current = arr[i];

            int tempMax = Math.max(current,
                    Math.max(prevMax * current,
                            prevMin * current));

            int tempMin = Math.min(current,
                    Math.min(prevMax * current,
                            prevMin * current));

            prevMax = tempMax;
            prevMin = tempMin;

            globalMax = Math.max(globalMax, prevMax);
        }

        System.out.println(globalMax);
    }
}
