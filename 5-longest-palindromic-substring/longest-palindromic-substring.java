class Solution {
    public String longestPalindrome(String s) {
       int l =0, r = 0;
        for(int i=0;i<s.length();i++){
            // find when length is odd of palindrome(1 centre)
            int len1 = expand(s,i,i);
            // find when length is even of palindrome (there'r 2 center)
            int len2 = expand(s,i,i+1);
            // find max length
            int len = Math.max(len1,len2);
             if (len > r - l + 1) {

                l = i - (len - 1) / 2;
                r = i + len / 2;
            }
        }

        return s.substring(l, r + 1);

        }

    int expand(String s, int l, int r){
        while(l>=0 && r<s.length()){
            if(s.charAt(l) != s.charAt(r)) break;

            l--;
            r++;
        }
        return r-l-1; // length of palindrome
       } 
    }