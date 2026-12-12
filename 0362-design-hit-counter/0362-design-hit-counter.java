class HitCounter {
    
    // 1. I need to store all timestamp
    // 2. quick access to said timestamp -> binary search
    // 3.  <= first true, >=first true

    // [1,2,3,4,300,301] 
    List<Integer> list;
    
public HitCounter() {
         list = new ArrayList<>();
    }
    
    void hit(int timestamp) {
        list.add(timestamp);
    }
    
    int getHits(int timestamp) {
       int upperBoundIdx = binarySearch(list, timestamp);
       int lowerBoundIdx = binarySearch(list, timestamp - 300);
       return upperBoundIdx - lowerBoundIdx;
       
    }
    int binarySearch(List<Integer> list, int target){
       int l = 0;
       int r = list.size() - 1;
        int res = -1;
        while (l <= r){
            int m = (l + r) >> 1;
            if (list.get(m) <= target){
                res = m;
                l = m + 1;
            } else {
                r = m - 1;
            }
            
        }
        return res + 1;
    }
};

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter* obj = new HitCounter();
 * obj->hit(timestamp);
 * int param_2 = obj->getHits(timestamp);
 */