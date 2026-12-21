class Solution {
    public int romanToInt(String s) {
        int sum =0, totalSum = 0, prev =0;
        for(int i=s.length()-1;i>=0;i--){
            char ch = s.charAt(i);
            switch(ch){
                case 'I': sum = 1; break;
                case 'V': sum = 5; break;
                case 'X': sum = 10; break;
                case 'L': sum = 50; break;
                case 'C': sum = 100; break;
                case 'D': sum = 500; break;
                case 'M': sum = 1000; break;
            }
           if(sum < prev) totalSum -= sum;
            else totalSum += sum;

            prev = sum;
        }
          return totalSum;
    }
}