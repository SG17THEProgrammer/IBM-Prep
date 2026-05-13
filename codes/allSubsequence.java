//need to print all the subsequences

import java.util.ArrayList;
import java.util.List;


class allSubsequence{
    static List<List<Integer>> res = new ArrayList<>() ; 
    static List<Integer> ans = new ArrayList<>();
    
    public static void solve(int[] arr , int i){
        int n = arr.length ; 
        if(i==n){
            res.add(new ArrayList<>(ans)) ; 
            return ; 
        }
        
        // Take ith elem
        ans.add(arr[i]);
        solve(arr, i + 1);

        // Backtrack
        ans.remove(ans.size() - 1);

        // skip ith elem
        solve(arr, i + 1);

    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 1}; 

        solve(arr , 0 ) ;

        System.out.println(res) ; 
    }
}