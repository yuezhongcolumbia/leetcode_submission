class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        // 1 2 7 8
        // 3 6 7

        // 1. how many buses 
        // 2. visit set to dedup, members node with specifc numbers(stop)
        // 3. how to construct the graph?

        // 1 : 2 7 8 
        // 7 : 3 6

        // 1 : 2 7 8
        // 2 : 1 7 8
        // 7 : 1 2 8 3 6
        // 8 : 1 2 7 
        // 3 : 6 7 
        // 6: 3 7 

        // Map<Integer, Set<Integer>> graph
        // bus = 1; 1 2 7 8
        // bus = 2 ; 3 6


        // 15 : 4 5 19  bus= 1

        // 1. enqueue source + all neighbors add to visit set
        // 2. layered bfs, increment step, step starting at 1;


        //PlanB
    //    0: 1
    //    1: 0

    //    1 : 0
    //    2 : 0
    //    7: 0, 1
    //    3 : 1
    //    6 : 1





    //    1. how to construct the graph
    //    2. how do I know which bus route I hopped on first? reverse map
        
        if (source == target) return 0;
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visit = new HashSet<>();
        int step = 1;
        //making a graph
        for(int i = 0; i < routes.length; i++){
            for(int stop: routes[i]){
                graph.computeIfAbsent(stop, k -> new HashSet<>()).add(i);
            }
        }
        //enqueue
        if (!graph.containsKey(source) || !graph.containsKey(target)) return -1;
        for(int route: graph.get(source)){
            q.add(route);
            visit.add(route);
        }
        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0; i < size; i++){
                int curRoute = q.poll();
                for(int stop: routes[curRoute]){
                    if (stop == target) return step;
                    for(int nextRoute: graph.get(stop)){
                        if (!visit.contains(nextRoute)){
                            q.add(nextRoute);
                            visit.add(nextRoute);
                        }
                    }
                }
            }
            step++;
        }
        return -1;

       



    }
}