class Solution {
 boolean dfs(char[][]board,String word,int i,int j,int index,boolean[][] vis){
        int m=board.length;
        int n=board[0].length;
        if(index==word.length()){
            return true;
        }
        if(i<0||j<0||i>=m||j>=n||board[i][j] !=word.charAt(index) || vis[i][j]){
            return false;
        }
        vis[i][j]=true;
           boolean found=dfs(board,word,i+1,j,index+1,vis)||
                  dfs(board,word,i-1,j,index+1,vis)||
                  dfs(board,word,i,j+1,index+1,vis)||
                  dfs(board,word,i,j-1,index+1,vis); 
        vis[i][j]=false;
        return found;          
    }
    public boolean exist(char[][] board, String word) {
    boolean[][] vis=new boolean[board.length][board[0].length];
     for(int i=0;i<board.length;i++){
        for(int j=0;j<board[0].length;j++){
         if(board[i][j]==word.charAt(0) && !vis[i][j]){
            if(dfs(board,word,i,j,0,vis)){
                return true;
            }
         }
        }
     }  
     return false; 
    }
}