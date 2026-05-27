package programPractice;

import java.util.HashSet;
import java.util.Set;

public class Problem {

    public static void main(String[] args){
        String inp = "pwwgg";
        int i=0,j=0,max=0;
        Set<Character> set = new HashSet<>();
        while(j<inp.length()){
            if(!set.contains(inp.charAt(j))){
                set.add(inp.charAt(j));
                max=Math.max(max,j-i+1);
                j++;
            }else{
                set.remove(inp.charAt(i));
                i++;
            }
        }
        System.out.println(max);
    }
}
