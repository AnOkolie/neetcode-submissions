class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] graph = new ArrayList[numCourses];
        Arrays.setAll(graph,index -> new ArrayList<>());
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        int[] indegree = new int[numCourses];
        for(int[] arr : prerequisites){
            int course = arr[0];
            int prereq = arr[1];
            indegree[course]++;
            graph[prereq].add(course);
        }
        for(int num=0; num<numCourses; num++){
            if(indegree[num] == 0){
                queue.offer(num);
            }
        }
        
        while(!queue.isEmpty()){
            int prereq = queue.poll();
            numCourses--;
            for(int i : graph[prereq]){
                indegree[i]--;
                if(indegree[i] == 0){
                    queue.offer(i);
                }
            }
        }
        return numCourses == 0;
    }
}
