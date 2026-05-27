package programPractice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class substringSlidingWindow {
    public static void main(String[] args){
        String s = "aabacbebebe";
        int k = 3;

        Map<Character, Integer> map = new HashMap<>();
        int i = 0, max = 0;

        for(int j = 0; j < s.length(); j++){
            char ch = s.charAt(j);

            // add current character
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // shrink window if distinct chars > k
            while(map.size() > 2){
                char leftChar = s.charAt(i);
                map.put(leftChar, map.get(leftChar) - 1);

                if(map.get(leftChar) == 0){
                    map.remove(leftChar);
                }
                i++;
            }

            // update max length
            max = Math.max(max, j - i + 1);
        }

        System.out.println(max);
    }
}
