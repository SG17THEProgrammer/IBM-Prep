import java.util.ArrayList;

class indicesOfHighLoadTimestamp{
    public static   int[] solve( int [] arr ){
        int n = arr.length ;
        long sum=0 ; 
        for(int elem : arr) sum+=elem ; 
        // long avgLoad = sum / n ; 

        // System.out.println(avgLoad);

        ArrayList<Integer> list  = new ArrayList<>() ; 

        for(int i=0;i<n;i++){
            if((long) arr[i] * n  > 2 * sum) list.add(i) ; 
        }

        int [] res = new int[list.size()] ; 

        for(int i =0 ;i<list.size() ;i++){
            res[i] = list.get(i) ; 
        }

        return res;
    } 
    public static void main(String[] args) {
        int [] arr = {1,2,9} ; 
        int [] ans = solve(arr);

        for (int i : ans) {
            System.out.println(i);
        }
    }
}