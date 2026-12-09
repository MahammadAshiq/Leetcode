class Solution {
    public int uniquePaths(int m, int n) {
        int N=m+n-2;
        int M=Math.min(m-1,n-1);
        long total=1;
        for(int i=1;i<=M;i++)
        {
            total=total*(N-M+i)/i;
        }
        return (int)total;
    }
}