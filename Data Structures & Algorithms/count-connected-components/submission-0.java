class Solution {
    public void bfs(int node, ArrayList<Integer>graph[], boolean vis[]){
        Queue<Integer>q=new LinkedList<>();
        q.add(node);

        while(!q.isEmpty()){
            int curr=q.remove();
            vis[curr]=true;
            for(int nbr: graph[curr]){
                if(!vis[nbr]){
                    q.add(nbr);
                    vis[nbr]=true;
                }
            }
        }
    }
    public int countComponents(int n, int[][] edges) {
        ArrayList<Integer>graph[]=new ArrayList[n];
        for(int i=0; i<n; i++){
            graph[i]=new ArrayList<>();
        }
        for(int e[]: edges){
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        boolean vis[]=new boolean[n];
        int cnt=0;
        for(int i=0; i<n; i++){
            if(!vis[i]){
                cnt++;
                bfs(i, graph, vis);
            }
        }
        return cnt;
    }
}
