class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    public boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char digit='1';digit<='9';digit++){
                        if(isSafe(board,i,j,digit)){
                            board[i][j]=digit;
                        if(solve(board)){
                            return true;
                        }
                        board[i][j]='.';
                    }
                  }
                  return false;
                }
            }
        }
        return true;
    }
    public boolean isSafe(char[][] board,int row,int col,char digit){
        for(int sr=0;sr<9;sr++){
            if(board[sr][col]==digit){
                return false;
            }
        }

        for(int sc=0;sc<9;sc++){
            if(board[row][sc]==digit){
                return false;
            }
        }

        int sr = (row/3)*3;
        int sc = (col/3)*3;

        for(int i=sr;i<sr+3;i++){
            for(int j=sc;j<sc+3;j++){
                if(board[i][j]==digit){
                    return false;
                }
            }
        }
        return true;
    }
}