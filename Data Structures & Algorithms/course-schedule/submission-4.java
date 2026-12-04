class Solution {
    boolean[] rec;
    boolean[] vis;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = new ArrayList[numCourses];
        rec = new boolean[numCourses];
        vis = new boolean[numCourses];
        for(int i = 0; i < numCourses; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] pre: prerequisites){
            graph[pre[1]].add(pre[0]);
        }

        for(int i = 0; i < numCourses; i++){
            if(findCycle(graph, i)){
                return false;
            }
        }
        return true;
    }

    public boolean findCycle(List<Integer>[] graph, int i){
        if(rec[i]){
            return true;
        }
        if(vis[i]){
            return false;
        }

        rec[i] = true;
        vis[i] = true;

        for(int course: graph[i]){
            if(findCycle(graph, course)){
                return true;
            }
        }

        rec[i] = false;
        return false;
    }
}
