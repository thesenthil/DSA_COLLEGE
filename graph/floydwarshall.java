class Solution {
    public void floydWarshall(int[][] dist) {
        // Code here
        int V= dist.length;
        int INF = 1_000_000_00;
        for(int k=0; k<V; k++){
            for(int j=0; j<V;j++){
                for(int i=0; i<V;i++){
                    if(dist[i][k]!=INF && dist[k][j]!= INF
                    && dist[i][k]+dist[k][j]< dist[i][j])
                        dist[i][j]= dist[i][k]+dist[k][j];
                    
                }
            }
        }
    }
}