class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen = 0;
        int left = 0;
        HashSet<Character> seen = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            while (seen.contains(current)) {
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(current);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}