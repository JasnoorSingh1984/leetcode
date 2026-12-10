class Solution {
    public int findCircleNum(int[][] arr) {
        int m=arr.length;

        int count=0;
        boolean[] vis=new boolean[m];
        for (int i=0;i<m;i++){
            if (!vis[i]){
                dfs(i,arr,vis);
                count++;
            }
        }

        return count;
    }

    public void dfs(int i,int[][] arr,boolean[] vis){
        int m=arr.length;
        vis[i]=true;
        for (int j=0;j<m;j++){
            if (arr[i][j]==1 && !vis[j]){
                dfs(j,arr,vis);
            }
        }
    }

    // public void bfs(int i,int[][] arr,boolean[] vis){
    //     int m=arr.length;
    //     Queue<Integer> q=new LinkedList<>();
    //     q.add(i);

    //     while (!q.isEmpty()){
    //         int curr=q.remove();
    //         for (int j=0;j<m;j++){
    //             if (arr[curr][j]==1 && vis[j]==false){
    //                 q.add(j);
    //                 vis[j]=true;
    //             }
    //         }
    //     }

    // }
}