class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen=0;
        int maxFreq=0;
        int left=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int right=0;right<s.length();right++){
            char rightChar=s.charAt(right);
            map.put(rightChar,map.getOrDefault(rightChar,0)+1);
            maxFreq=Math.max(maxFreq,map.get(rightChar));

            while((right-left+1)-maxFreq>k){
                char leftChar=s.charAt(left);
                map.put(leftChar,map.get(leftChar)-1);
                left++;
            }
            
            maxLen=Math.max((right-left+1),maxLen);
        }
        return maxLen;
    }
}