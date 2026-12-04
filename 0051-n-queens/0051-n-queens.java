class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        countQueens(n,0,board,ans);
        return ans;
    }
    public void countQueens(int n,int row,char[][] board,List<List<String>> ans){
        if(row==n){
            List<String> list = new ArrayList<>();
            for(int i=0;i<n;i++){
                list.add(new String(board[i]));
            }
            ans.add(list);
            return;
        }
        for(int col=0;col<board[0].length;col++){
          if(isSafe(row,col,board)){
            board[row][col]='Q';
            countQueens(n,row+1,board,ans);
            board[row][col]='.';
          }
        }
    }


    public boolean isSafe(int row,int col,char[][] board){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        int r = row-1;
        int c = col-1;
        while(r>=0 && c>=0){
            if(board[r][c]=='Q'){
                return false;
            }
            r--;
            c--;
        }

        r = row-1;
        c = col+1;
        while(r>=0 && c<board[0].length){
            if(board[r][c]=='Q'){
                return false;
            }
            r--;
            c++;
        }
     return true;
    }
}