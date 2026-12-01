class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        HashMap<Integer,List<Integer>>adj = new HashMap<>();
        for(int i=0;i<n;i++){
            adj.put(i,new ArrayList<>());
        }

        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        return dfs(source,destination,adj,visited);
    }

    static boolean dfs(int node,int destination,Map<Integer,List<Integer>> adj,boolean[] visited){
        if(node==destination){
            return true;
        }
        visited[node]=true;
        for(int i=0;i<adj.get(node).size();i++){
            int ngh = adj.get(node).get(i);
            if(!visited[ngh]){
                if(dfs(ngh,destination,adj,visited)){
                    return true;
                }
            }
        }
        return false;
    }
}