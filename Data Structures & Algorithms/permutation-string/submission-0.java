class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int maxLen=0;
        int left=0;
        int[] s1count=new int[26];
        int[] windowcount=new int[26];
        for(int i=0;i<s1.length();i++){
            s1count[s1.charAt(i)-'a']++;
        }
        for(int right=0;right<s2.length();right++){
            char rightChar=s2.charAt(right);
            windowcount[rightChar-'a']++;
            if(right-left+1>s1.length()){
                windowcount[s2.charAt(left)-'a']--;
                left++;
            }
            if(Arrays.equals(s1count,windowcount)){
                return true;
            }
        }
        return false;
    }
}
