class Solution {
    public String longestCommonPrefix(String[] strs) {
      // Loop through each character of the first string
        for (int i = 0; i < strs[0].length(); i++) {
            // Compare this character with all other strings
            for (String s : strs) {
                // If string ends OR characters don't match
                if (i == s.length() || s.charAt(i) != strs[0].charAt(i)) {

                    // Return prefix from 0 to i-1
                    return strs[0].substring(0, i);
                }
            }
        }
        // If no mismatch found, return first string
        return strs[0];  
    }
}