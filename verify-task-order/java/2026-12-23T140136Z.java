class Solution {
    public boolean canFinishAllTasks(int numTasks, int[][] prereqs) {
        int[] states = new int[numTasks];
        
        Map<Integer, List<Integer>> graph = new HashMap<>();
        
        for (int[] prereq : prereqs) {
            if (!graph.containsKey(prereq[0])) {
                graph.put(prereq[0], new ArrayList<>());
            }
            
            graph.get(prereq[0]).add(prereq[1]);
        }

        for (int i = 0; i < numTasks; i++) {
            if (!dfs(graph, states, i)) {
                return false;
            }
        }
        
        return true;
    }
    
    private boolean dfs(Map<Integer, List<Integer>> graph, int[] states, int i) {
        if (states[i] == 1) return false;
        if (states[i] == 2) return true;
        if (graph.get(i) == null) return true;
        
        states[i] = 1;

        for (int j : graph.get(i)) {
            if (!dfs(graph, states, j)) {
                return false;
            }
        }

        states[i] = 2;
        return true;
    }
}
