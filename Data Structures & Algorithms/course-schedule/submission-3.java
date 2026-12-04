class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = new ArrayList[numCourses];
        for(int i = 0; i < numCourses; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] pre: prerequisites){
            graph[pre[1]].add(pre[0]);
        }
        boolean[] rec = new boolean[numCourses];
        boolean[] vis = new boolean[numCourses];

        for(int i = 0; i < numCourses; i++){
            if(findCycle(graph, i, rec, vis)){
                return false;
            }
        }
        return true;
    }

    public boolean findCycle(List<Integer>[] graph, int i, boolean[] rec, boolean[] vis){
        if(rec[i]){
            return true;
        }
        if(vis[i]){
            return false;
        }

        rec[i] = true;
        vis[i] = true;

        for(int course: graph[i]){
            if(findCycle(graph, course, rec, vis)){
                return true;
            }
        }

        rec[i] = false;
        return false;
    }
}
