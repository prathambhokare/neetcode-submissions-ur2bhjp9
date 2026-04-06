class Solution {
    public Map<Integer,List<Integer>> buildGraph(int[][] edges) {
        Map<Integer,List<Integer>> graph=new HashMap<>();
        for (int i=0;i<edges.length;i++) {
            int x=edges[i][0];
            int y=edges[i][1];
            List<Integer> list=graph.getOrDefault(x,new ArrayList<>());
            list.add(y);
            graph.put(x,list);
            List<Integer> listrev=graph.getOrDefault(y,new ArrayList<>());
            listrev.add(x);
            graph.put(y,listrev);
        }
        return graph;
    }
    public void dfs(int parent,Map<Integer,List<Integer>> graph,Set<Integer> visited) {
        
        List<Integer> childList=graph.getOrDefault(parent,new ArrayList<>());

        visited.add(parent);

        for (int i=0;i<childList.size();i++) {
            if (!visited.contains(childList.get(i))) {
                dfs(childList.get(i),graph,visited);
            }
        }

    }
    public int countComponents(int n, int[][] edges) {
        Map<Integer,List<Integer>> graph=buildGraph(edges);
        Set<Integer> visited=new HashSet<>();
        int ans=0;
        for (int i=0;i<n;i++) {
            if (!visited.contains(i)) {
                dfs(i,graph,visited);
                ans=ans+1;
            }
        }
        return ans;
    }
}
