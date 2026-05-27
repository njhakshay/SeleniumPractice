package programPractice;

import java.util.LinkedList;
import java.util.Queue;

public class SlidingWindow {
    public static void main(String[] args) {
        int[] arr = {12,-1,-7,8,-15,30,16,28};
        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        for(int i=0; i<arr.length; i++) {

            // add negative numbers index
            if(arr[i] < 0) {
                q.offer(i);
            }

            // window formed
            if(i >= k-1) {

                // remove elements outside window
                while(!q.isEmpty() && q.peek() <= i-k) {
                    q.poll();
                }

                // print first negative
                if(q.isEmpty()) {
                    System.out.print(0 + " ");
                } else {
                    System.out.print(arr[q.peek()] + " ");
                }
            }
        }
    }
}
