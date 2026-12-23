class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[2],b[2]));
        for(int i = 0; i < nums1.length; i++){
            minHeap.offer(new int[]{i, 0, nums1[i] + nums2[0]});
        }
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < k; i++){
            int[] cur = minHeap.poll();
            int r1 = cur[0];
            int r2 = cur[1];
            List<Integer> curSum = new ArrayList<>();
            curSum.add(nums1[r1]);
            curSum.add(nums2[r2]);
            res.add(curSum);
            if (r2  + 1< nums2.length){
                minHeap.offer(new int[]{r1, r2 + 1, nums1[r1] + nums2[r2 + 1]});
            }
            
        }
        return res;
    }
     
}