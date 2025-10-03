public class longestsubarraySum {
    public static void main(String[] args) {
        int arr[] = {2,3,5,1,9};
        int target = 10;
        int n = arr.length;
        int len =0;
        
        for(int i = 0; i<n;i++){
            
            for(int j = i; j<n; j++){
                int s = 0;
                for(int K = 0; K<=j;K++){
                    s += arr[K];
                }
                if(s ==target){
                    len = Math.max(len, j-i+1);
                }
                }

                 
            }
            System.out.println(len);
        }
}
