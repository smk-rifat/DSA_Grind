class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            int len = s.length();
            sb.append('#').append(len).append('#').append(s);
        }
        return sb.toString();
    }
    public List<String> decode(String str) {
          List<String> ans = new ArrayList<>();
          int i = 0;
          while (i < str.length()) {
             int j = i + 1;
             while(str.charAt(j) != '#'){
                j++;
             }
             int l = Integer.parseInt(str.substring(i + 1, j));
             String cur = str.substring(j+1, j + l + 1);
             ans.add(cur);  
             i = j + 1 + l;
            
          }
          return ans;
    }
}