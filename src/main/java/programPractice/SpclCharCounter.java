package programPractice;

import java.util.HashSet;
import java.util.Set;

public class SpclCharCounter {
    public static void main(String[] args) {
        String a = "a@@@b!!#cc$$$";
        StringBuilder sb = new StringBuilder();
        int currentCount=1;
        char[] arr = a.toCharArray();
        int i=0;
        while(i<arr.length){
            if(!Character.isLetterOrDigit(arr[i]) && arr[i]!=' '){
                int j=i+1;
                currentCount=1;
                while(j<arr.length && (arr[j]==arr[i])){
                    currentCount++;
                    j++;
                }
                if(currentCount>1){
                    sb.append(arr[i]);
                    sb.append(currentCount);
                }
                i=j;
            }else{
                sb.append(arr[i]);
                i++;
            }
        }
        System.out.println(sb);
    }
}
