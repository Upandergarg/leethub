class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String c="";
        for(String w: words){
            c+=w;
            if(s.equals(c))return true;
        }
        return false;
    }
}