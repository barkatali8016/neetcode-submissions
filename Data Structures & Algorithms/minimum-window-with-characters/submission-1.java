class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length() || t.length()==0){
            return "";
        }
        int[] freq=new int[128];

        for(char ch:t.toCharArray()){
            freq[ch]++;
        }
        int left=0;
        int right=0;
        int leftIndex=-1;
        int rightIndex=-1;
        int requiredChar=t.length();
        int minLength=Integer.MAX_VALUE;
        while(right<s.length()){
            char ch=s.charAt(right);
            if(freq[ch]>0)
               requiredChar--;
            freq[ch]--;
               while(requiredChar==0){
                    if((right-left+1)<minLength)
                    {
                    minLength=right-left+1;
                    leftIndex=left;
                    rightIndex=right;
                    }
                    char leftCh=s.charAt(left);
                    freq[leftCh]++;
                    if(freq[leftCh]>0){
                        requiredChar++;
                    }
                    left++;
               }
               right++;
        }
        if(leftIndex==-1)
        return "";
        return s.substring(leftIndex,rightIndex+1);
    }
}
