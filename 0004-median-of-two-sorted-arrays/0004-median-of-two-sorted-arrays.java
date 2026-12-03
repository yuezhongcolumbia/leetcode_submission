class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // 1 2
        // 1 2 3   1 1 2 2 3
        
        int len1 = nums1.length;
        int len2 = nums2.length;
        if (len1 > len2){
            return findMedianSortedArrays(nums2, nums1);
        }
        int half = (len1 + len2) / 2;
        int l = 0;
        int r = len1;
    
        int leftMax = -1;
        int rightMin = -1;
        while(l <= r){
            int m = (l + r) >> 1;
            int aLeft = m == 0 ? Integer.MIN_VALUE : nums1[m - 1];
            int aRight = m == nums1.length ? Integer.MAX_VALUE: nums1[m]; 
            int bLeft = (half - m == 0) ? Integer.MIN_VALUE : nums2[half - m - 1];
            int bRight = (half - m == nums2.length) ? Integer.MAX_VALUE : nums2[half - m];
            if (aLeft > bRight){
                r = m - 1;
            } else if (bLeft > aRight ){
                l = m + 1;
            } else {
               leftMax = Math.max(aLeft, bLeft);
               rightMin = Math.min(aRight, bRight);

                break;
            }

        }
        if ((len1 + len2) % 2 == 0){
            return (double)((leftMax + rightMin) / 2.0);
        } else {
            return (double)(rightMin);
        }
   


    }
}