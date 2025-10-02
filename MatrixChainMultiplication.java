class Solution {
    
    static int minRec(int[] arr, int i, int j, int[][] memo){
        
        if(i + 1 == j) return 0;
        
        if(memo[i][j] != -1) return memo[i][j];
        
        int res = Integer.MAX_VALUE;
        
        for(int k=i+1; k<j ; k++){
            int curr = minRec(arr, i, k, memo)
            +minRec(arr, k, j, memo)
            +arr[i] * arr[k] *arr[j];
            
            res = Math.min(curr, res);
        }
        memo[i][j] = res;
        return res;
        
    }
    
    static int matrixMultiplication(int arr[]) {
 
        int n = arr.length;
        int[][] memo = new int[n][n];
        
        for(int[] row: memo){
            Arrays.fill(row, -1);
        }
         return minRec(arr, 0, n-1, memo);
    }
}
