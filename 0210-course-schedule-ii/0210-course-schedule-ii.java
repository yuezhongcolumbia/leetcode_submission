class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // [0,1] [1,2] [2,3]
        //set up graph, neighbor
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int[] neighbor = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] prerequisite: prerequisites){
            int pre = prerequisite[1];
            int crs = prerequisite[0];
            graph.get(pre).add(crs);
            neighbor[crs]++;
        }
        //queue leaves, add them to result as well
        Queue<Integer> q = new LinkedList<>();
        List<Integer> res = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            if (neighbor[i] == 0){
                res.add(i);
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int nextCourse: graph.get(cur)){
                neighbor[nextCourse]--;
                if (neighbor[nextCourse] == 0){
                    q.add(nextCourse);
                    res.add(nextCourse);
                }
            }
        }
        //if res list is smaller than numCourses means there are cycles.
        if (res.size() < numCourses){
            return new int[]{};
        }
        int[] result = new int[numCourses];
        for(int i = 0; i < res.size(); i++){
            result[i] = res.get(i);
        }
        return result;
    }
}