package code;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKDistinctCharacters {
	public static int longestSubstringKDistinct(String s, int k) {
        if (s == null || s.length() == 0 || k == 0) return 0;

        Map<Character, Integer> map = new HashMap<>();
        int left = 0, maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            // Add character to map
            map.put(current, map.getOrDefault(current, 0) + 1);
            // Shrink window if more than k distinct characters
            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }
            // Update max length
            maxLength = Math.max(maxLength, i - left + 1);
        }
        
        
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "eceba";
        //String s = "aaabbcc";
        
        int k = 2;
        System.out.println(longestSubstringKDistinct(s, k)); // Output: 3
    }
}
