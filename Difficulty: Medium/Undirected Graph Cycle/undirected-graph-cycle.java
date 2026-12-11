class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis=new boolean[adj.size()];
        for (int i=0;i<adj.size();i++){
            if (!vis[i]){
                if (bfs(i,adj,vis)) return true;
            }
        }
        return false;
    }
    
    public boolean bfs(int i,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        vis[i]=true;
        Queue<List<Integer>> q=new LinkedList<>();
        q.add(List.of(i,-1));
        while (!q.isEmpty()){
            List<Integer> l=q.remove();
            int curr=l.get(0);
            int parent=l.get(1);
            
            for (int ele:adj.get(curr)){
                if (ele!=parent && vis[ele]){
                    return true;
                }else if (ele!=parent){
                    q.add(List.of(ele,curr));
                    vis[ele]=true;
                }
            }
        }
        
        return false;
    }
}