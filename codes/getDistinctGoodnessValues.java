import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class getDistinctGoodnessValues{

    static Set<Integer> ans = new HashSet<>();

    public static void solve (  int[] arr , int i , int p , int currOR){
        int n = arr.length ; 

        if(i>=n)  {
            ans.add(currOR);
            return; 
        }

        //take ith elem
        if(p==-1 || arr[p] < arr[i]) // LIS waali condition
            solve(arr , i+1 , i , currOR | arr[i]) ; 

        //skip ith elem
        solve(arr, i+1, p, currOR);

    }

    public static List<Integer> distinctGoodnessValues (int[] arr){
        //recursion

        //       start idx   prev idx  currOR
        solve(arr , 0 , -1 , 0 ) ; 

         List<Integer> result = new ArrayList<>(ans);
         //subsequence ka OR krna hai and the values should be unique + sorted.

         Collections.sort(result);

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 1}; 
        List<Integer> res = distinctGoodnessValues(arr);

        System.out.println(res);
        
    }
} 