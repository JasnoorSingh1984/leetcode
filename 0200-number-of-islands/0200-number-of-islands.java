class Solution {
    public int numIslands(char[][] arr) {
        int m=arr.length;
        int n=arr[0].length;

        boolean[][] vis=new boolean[m][n];
        int count=0;
        for (int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                if (arr[i][j]=='1' && !vis[i][j]){
                    bfs(i,j,arr,vis);
                    count++;
                }
            }
        }

        return count;
    }

    public void bfs(int i,int j,char[][] arr,boolean[][] vis){
        Queue<List<Integer>> q=new LinkedList<>();
        q.add(List.of(i,j));
        while (!q.isEmpty()){
            List<Integer> l=q.remove();
            int row=l.get(0);
            int col=l.get(1);

            if (row>0 && !vis[row-1][col] && arr[row-1][col]=='1'){
                q.add(List.of(row-1,col));
                vis[row-1][col]=true;
            }

            if (col>0 && !vis[row][col-1] && arr[row][col-1]=='1'){
                q.add(List.of(row,col-1));
                vis[row][col-1]=true;
            }

            if (row+1<arr.length && !vis[row+1][col] && arr[row+1][col]=='1'){
                q.add(List.of(row+1,col));
                vis[row+1][col]=true;
            }
            if (col+1<arr[0].length && !vis[row][col+1] && arr[row][col+1]=='1'){
                q.add(List.of(row,col+1));
                vis[row][col+1]=true;
            }
        }
    }
}