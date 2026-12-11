class Solution {

    boolean topoSortUsingStackDfs(
        ArrayList<ArrayList<Integer>> adj,
        Deque<Integer> stack,
        int node,
        boolean[] visited,
        boolean[] pathVisited
    ){
        visited[node] = true;
        pathVisited[node] = true;

        for(int neighbour : adj.get(node)){

            if(!visited[neighbour]){
                if(!topoSortUsingStackDfs(
                    adj, stack, neighbour, visited, pathVisited
                )){
                    return false;
                }
            }
            else if(pathVisited[neighbour]){
                return false;
            }
        }

        pathVisited[node] = false;
        stack.push(node);

        return true;
    }

    public String foreignDictionary(String[] words) {

        ArrayList<int[]> edges = new ArrayList<>();
        int n = 26;

        boolean[] present = new boolean[n];

        // Mark existing characters
        for(String word : words){
            for(char ch : word.toCharArray()){
                present[ch - 'a'] = true;
            }
        }

        // Find edges
        for(int i = 0; i < words.length - 1; i++){

            String word1 = words[i];
            String word2 = words[i + 1];

            int len = Math.min(word1.length(), word2.length());
            int size = edges.size();

            for(int j = 0; j < len; j++){

                if(word1.charAt(j) != word2.charAt(j)){

                    edges.add(new int[]{
                        word1.charAt(j) - 'a',
                        word2.charAt(j) - 'a'
                    });

                    break;
                }
            }

            if(size == edges.size() && word1.length() > word2.length()){
                return "";
            }
        }

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(edge[1]);
        }

        // Topological sort
        Deque<Integer> stack = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        boolean[] pathVisited = new boolean[n];

        for(int i = 0; i < n; i++){

            if(present[i] && !visited[i]){

                if(!topoSortUsingStackDfs(
                    adj, stack, i, visited, pathVisited
                )){
                    return "";
                }
            }
        }

        StringBuilder result = new StringBuilder();

        while(!stack.isEmpty()){
            result.append((char)(stack.pop() + 'a'));
        }

        return result.toString();
    }
}