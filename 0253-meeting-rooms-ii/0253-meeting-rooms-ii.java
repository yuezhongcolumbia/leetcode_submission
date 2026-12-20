class Solution {
    public int minMeetingRooms(int[][] intervals) {
        // 0                        30
        //     5----10   15----20

        // minHeap with endtime;
        // sort start time

        // [30,15]

        // 2 ---- 4   7----10
        // 4,  
        
        //sort
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        //minHeap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int res = 0;
        for(int i = 0; i < intervals.length; i++){
            int start = intervals[i][0];
            int end = intervals[i][1];
            while(!minHeap.isEmpty() && minHeap.peek() <= start){
                minHeap.poll();
            }
            minHeap.offer(end);
            res = Math.max(res, minHeap.size());
        }
        return res;
           
    }
}