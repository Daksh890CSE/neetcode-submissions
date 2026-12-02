class Solution {
    public String minWindow(String s, String t) {
        if (s.length()<t.length()) return "";
        HashMap<Character,Integer> map=new HashMap<>();
        int minLen=Integer.MAX_VALUE;
        int minStart=0;
        int required=t.length();
        int left=0;
        for(int i=0;i<t.length();i++){
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        }
        for(int right=0;right<s.length();right++){
            char rchar=s.charAt(right);
            if(map.getOrDefault(rchar,0)>0){
                required--;
            }
            map.put(rchar,map.getOrDefault(rchar,0)-1);
            while(required==0){
                if(right-left+1<minLen){
                    minLen=right-left+1;
                    minStart=left;
                }
                char lchar=s.charAt(left);
                map.put(lchar,map.getOrDefault(lchar,0)+1);
                if(map.get(lchar)>0){
                    required++;
                }
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE?"":s.substring(minStart,minStart+minLen);
    }
}
