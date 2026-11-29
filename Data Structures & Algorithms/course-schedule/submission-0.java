class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[]graph = new ArrayList[numCourses];
        Arrays.setAll(graph, index -> new ArrayList<>());
        int[]indegree = new int[numCourses];

        for(int[] arr : prerequisites){
            int course = arr[0];
            int preReq = arr[1];
            graph[preReq].add(course);
            indegree[course]++;
        }
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            int curr = queue.poll();
            numCourses--;
            for(int courses : graph[curr]){
                indegree[courses]--;
                if(indegree[courses] == 0){
                    queue.offer(courses);
                }
            }
        }
        
        return numCourses == 0 ? true : false;
    }
}
