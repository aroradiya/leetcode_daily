class Solution {
    public int diagonalSum(int[][] mat) {
        int m=mat.length; //row
        int n=mat[0].length; //col

        int sum=0;
        for(int i=0;i<m;i++){
            sum+=mat[i][i];
        }
        for(int i=0;i<m;i++){
            sum+=mat[i][m-i-1];
        }
        if(n%2==1){               //checks for odd 
            sum-=mat[n/2][n/2];   //if odd then sub the middle element from sum
        }
        return sum;
    }
}