import java.util.Arrays;

public class LIS {
    
    public static int solve(int [] arr , int i , int p ,  int dp[][]){
        int n = arr.length ; 
        if(i>= n) return 0 ; 
        
        int take =0 , skip = 0 ;  

        if(p!=-1 && dp[i][p]!=-1) return dp[i][p];
        //take
        if(p==-1 || arr[p] < arr[i]) take = 1 + solve(arr, i+1, i , dp) ; 

        //skip 
        skip = solve(arr, i+1, p,dp) ;

        if(p!=-1)
            dp[i][p] = Math.max(take, skip) ;

        return Math.max(take, skip) ; 

    }
    public static void main(String[] args) {
        int nums[] = {10,9,2,5,3,7,101,18} ; 
        // int nums[] = {0,1,0,3,2,3} ; 
        // int nums[] = {7,7,7,7,7,7,7} ; 

        //longest increasing subsequence

        int dp[][] = new int[2501][2501] ; 
        for(int [] arr : dp){
            Arrays.fill(arr, -1);
        }

                            //start idx    // prev idx
        System.out.println(solve(nums , 0 , -1 , dp));

    }
}
