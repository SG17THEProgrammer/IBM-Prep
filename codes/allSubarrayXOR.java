class allSubarrayXOR {

    public static int subarrayXOR(int[] arr) {
        int n = arr.length;

        // app 1

        // int resXor =0 ;
        // for(int i=0;i<n;i++){
        // int xor = 0 ;
        // for(int j=i;j<n;j++){
        // xor^=arr[j] ;

        // resXor ^= xor ;
        // }
        // }
        // return resXor ;

        // app2
        // (i+1) * (n-i) should be odd

        // int ans = 0;
        // for (int i = 0; i < n; i++) {
        //     if ((i + 1) % 2 != 0 && (n - i) % 2 != 0) 
        //         ans ^= arr[i];
        // }
        // return ans;


        //app 3 : app2 ko hi aur bhada diya
        int ans = 0;

        // if n is even the xor will be always 0 ;
        if (n % 2 == 0) {
            return 0;
        }

        // XOR elements at "even" indices
        for (int i = 0; i < n; i += 2) {
            ans ^= arr[i];
        }

        return ans ; 


    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 4 };
        // find the XOR of all subarrays

        System.out.println(subarrayXOR(arr));

    }
}