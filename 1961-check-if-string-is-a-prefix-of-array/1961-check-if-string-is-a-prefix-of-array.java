class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(String str : words){
            String st=sb.append(str).toString();
            if(st.equals(s)){
                return true;
            }
        }
        return false;
    }
}