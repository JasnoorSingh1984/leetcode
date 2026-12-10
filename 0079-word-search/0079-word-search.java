class Solution {
    public boolean exist(char[][] arr, String word) {
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr[0].length;j++){
                if (dfs(i,j,0,arr,word)){
                    return true;
                }
            }
        }

        return false;
    }

    public boolean dfs(int i,int j,int idx,char[][] arr,String word){
        if (idx==word.length()) return true;

        if (i<0 || j<0 || i>=arr.length || j>=arr[0].length || arr[i][j]!=word.charAt(idx)){
            return false;
        }

        char t=arr[i][j];
        arr[i][j]=0;

        boolean ok=
            dfs(i-1,j,idx+1,arr,word) ||
            dfs(i+1,j,idx+1,arr,word) ||
            dfs(i,j-1,idx+1,arr,word) ||
            dfs(i,j+1,idx+1,arr,word);

        arr[i][j]=t;

        return ok;
    }
}