class Solution {
    public int maxDepth(String s) {
      int count = 0, totalCount =0;
      for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        if(ch=='('){
             count++;
             if(totalCount<count) totalCount = count;
      }
      else if(ch==')') count--;
      }
      return totalCount;
    }
}