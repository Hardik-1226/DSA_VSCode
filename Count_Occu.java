public class Count_Occu {
    public static void main(String[] args) {
        int[] arr = {2,2,3,3,3,3,3,4};
        int x = 3;
        int first = First( arr,  x);
        int last = Last(arr, x);
        int ans = (first == -1)? 0 : (last-first+1);
        System.out.println(ans);

       
         }
          private static  int First(int[] arr, int x){
            int n = arr.length;
                            int low = 0; int high = n-1;
                            int ansFirst = -1;
                            while(low<= high){
                                int mid = low + (high - low)/2;
                                if(arr[mid]==x){
                                    ansFirst = mid;
                                    high = mid-1;
                                }
                                else if(arr[mid] <x){
                                        low = mid+1;
                                }                 
                                else{
                                    high = mid-1;
                                }       
                                }
                                return ansFirst;

        }
        private static int Last(int[] arr, int x){
            int n = arr.length;
            int low = 0; int high = n-1;
          int   ansLast = -1;
          while(low<= high){
            int mid = low + (high-low)/2;
            if(arr[mid]==x){
                ansLast = mid;
            low = mid+1;

            }
            else if(arr[mid]<x){
                low = mid+1;

            }       
            else{
                high = mid-1;
            }
           }
           return ansLast;

        }
        

}
