class Solution {
    public String longestCommonPrefix(String[] strs) {
        int len=0;
        String s="";
        String s1="";
        for (int i=0 ;i<strs.length;i++){
            if(strs[i].length()>len){
                len=strs[i].length();
                s=strs[i];
            }
        }
        for(int i=0;i<strs.length;i++){
            s1="";
            for(int j=0;j<Math.min(s.length(),strs[i].length());j++){
                if(strs[i].charAt(j)==s.charAt(j)){
                    s1+=s.charAt(j);
                }
                else{
                    break;
                }
            }
            if(s1.isEmpty()){
                return "";
            }
            s=s1;
        }
        return s;
    }
}