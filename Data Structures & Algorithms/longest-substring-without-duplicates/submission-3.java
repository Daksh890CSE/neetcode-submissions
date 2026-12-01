class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int maxLen=0;
        HashSet<Character> seen=new HashSet<>();
        for(int right=0;right<s.length();right++){
            char rightChar=s.charAt(right);
            while(seen.contains(rightChar)){
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(rightChar);
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}
