class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int l = 1, h=0;
        for(int n: nums){
            h = Math.max(h, n);
        }

        while(l<=h){
            int mid = l+(h-l)/2;
            int sum =0;
            for(int n : nums){
              sum += (n+mid-1)/mid;
            }
            if(sum<=threshold) h = mid-1;
            else l = mid+1;
        }
        return l;
    }
}