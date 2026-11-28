class Solution {
    public void rowcol(int[][] matrix,int row,int col)
    {
        for(int i=0;i<matrix[0].length;i++)
        {
            matrix[row][i]=0;
        }
        for(int j=0;j<matrix.length;j++)
        {
            matrix[j][col]=0;
        }
    }
    public void setZeroes(int[][] matrix) {
        
        int row=0;
        int col=0;
        int[][] visited = new int[matrix.length][matrix[0].length];
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
            {
                visited[i][j]=matrix[i][j];
            }
        }
        for(row=0;row<matrix.length;row++)
        {
            for(col=0;col<matrix[0].length;col++)
            {
                if(visited[row][col]==0)
                {
                    rowcol(matrix,row,col);
                }
            }
        }
    }
}