class Solution {
    private ArrayList<ArrayList<Integer>> generateAdjacencyList(int n, int[][] edges){
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<Integer>());
        }
        for(int i=0;i<edges.length;i++){
            int src=edges[i][0];
            int dest=edges[i][1];
            adj.get(src).add(dest);
            adj.get(dest).add(src);
        }

        return adj;
    }
    private void dfs(ArrayList<ArrayList<Integer>> adj,int n,int node,boolean[]visited){
        if(node==n)
            return;

        ArrayList<Integer> neighbours=adj.get(node);
        for(int i=0;i<neighbours.size();i++){
            int neighbour=neighbours.get(i);
            if(!visited[neighbour])
            {
                visited[neighbour]=true;
                dfs(adj,n,neighbour,visited);
            }
        }
    }
    public int countComponents(int n, int[][] edges) {
    ArrayList<ArrayList<Integer>> adj=generateAdjacencyList(n, edges);

        boolean [] visited=new boolean[n];
        int noOfComponent=0;
        for(int i=0;i<n;i++){
            
            if(!visited[i]){
                visited[i]=true;
                noOfComponent++;    
                dfs(adj,n,i,visited);
            }
        }
        return noOfComponent;
    }
}
