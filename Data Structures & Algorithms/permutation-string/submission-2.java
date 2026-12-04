class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] str=new int[26];
        int[] window=new int[26];
        int left=0;
        for(int i=0;i<s1.length();i++){
            char rchar=s1.charAt(i);
            str[rchar-'a']++;
        }
        for(int right=0;right<s2.length();right++){
            char rchar=s2.charAt(right);
            char lchar=s2.charAt(left);
            window[rchar-'a']++;
            if((right-left+1)>s1.length()){
                window[lchar-'a']--;
                left++;
            }
            if(Arrays.equals(str,window)) return true;
        }
        return false;
    }
}
