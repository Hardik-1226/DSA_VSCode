// public class ImplementLoweBound {
//     public static void main(String[] args) {
//         int arr[] = {3,5,8,15,19};
//         int x = 9;
//         int n = arr.length;
//         int low = 0; 
//         int high = n-1;
//         while(low<=high){
//             int mid = (low+high)/2;
//             if(arr[mid] >= x && arr[mid-1]<x){
//                 System.out.println(mid);
//                 break;
//             }
//             else if(arr[mid]>x){
//                 high = mid-1;

//             }
//             else {
//                 low = mid+1;
//             }
//         }
        
//     }
// }


// Upper Bound

public class ImplementLoweBound {
    public static void main(String[] args) {
        int arr[] = {3,5,8,9,15,19};
        int x = 9;
        int n = arr.length;
        int low = 0; 
        int high = n-1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]>x && arr[mid-1]<=x){
                System.out.println(mid);
                break;
            }
            else if(arr[mid]>x){
                high = mid-1;

            }
            else {
                low = mid+1;
            }
        }
        
    }
}
