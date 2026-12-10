class Solution {
    public boolean validPath(int n, int[][] arr, int start, int end) {
        List<List<Integer>> ajs=new ArrayList<>();
        for (int i=0;i<n;i++){
            ajs.add(new ArrayList<>());
        }

        for (int i=0;i<arr.length;i++){
            int a=arr[i][0];
            int b=arr[i][1];

            ajs.get(a).add(b);
            ajs.get(b).add(a);
        }

        boolean[] vis=new boolean[n];
        vis[start]=true;
        dfs(start,ajs,vis);

        return vis[end]==true;
    }

    public void dfs(int i,List<List<Integer>> arr,boolean[] vis){
        vis[i]=true;
        for (int ele:arr.get(i)){
            if (!vis[ele]){
                dfs(ele,arr,vis);
            }
        }
    }

    public void bfs(int start,List<List<Integer>> ajs,boolean[] vis){
        Queue<Integer> q=new LinkedList<>();
        q.add(start);
        while (!q.isEmpty()){
            int curr=q.remove();
            for (int ele:ajs.get(curr)){
                if (!vis[ele]){
                    q.add(ele);
                    vis[ele]=true;
                }
            }
        }
    }
}