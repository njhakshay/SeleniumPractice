package programPractice;

import java.util.HashMap;
import java.util.Map;

public class SlidingWindowWithMap {
    public static void main(String[] args) {
        String text="aaaaabbbbbccccc";
        int k=2;
        Map<Character,Integer>map = new HashMap<>();
        int maxCount=0;
        int i=0,j=0;
        if(text.length()==0 || k==0){
            System.out.println(0);return;
        }
        while(j<text.length()){
            map.put(text.charAt(j),map.getOrDefault(text.charAt(j),0)+1);
            if(map.size()<=k){
                maxCount=Math.max(maxCount,j-i+1);
                j++;
            }else{
                while(map.size()>k){
                    map.put(text.charAt(i),map.getOrDefault(text.charAt(i),0)-1);
                    if(map.get(text.charAt(i))==0)
                        map.remove(text.charAt(i));
                    i++;
                }
                j++;
            }
        }
        System.out.println(maxCount);
    }
}
