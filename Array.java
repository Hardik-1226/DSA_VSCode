

// Largest element in Array
// public class Array {
//     public static void main(String[] args) {
//         int arr[] = {2,5,12,64,2};
//         int maxNum= 0;
//         for(int i = 0; i<arr.length; i++){
//             if(arr[i] >maxNum){
//                 maxNum = arr[i];
//             }
//         }
//         System.out.println(maxNum);
//     }
// }


// Second largest element in the array

// public class Array{
//     public static void main(String[] args) {
//         int arr[] = { 3, 2 , 6, 76 , 23, 79, 89, 90,  };
//         int maxNum = 0;
//         int secMaxNum = 0;
//         for(int i = 0; i<arr.length; i++){
//             if(arr[i] >maxNum){
//                 maxNum = arr[i];
//             }
           
//         }
//          for(int i = 0; i<arr.length; i++){
//                 if(arr[i]> secMaxNum && arr[i]<maxNum){
//                     secMaxNum = arr[i];
//                 }
//             }
//         System.out.println(secMaxNum);
//     }
// }


// is array sorted

// public class Array{
//     public static void main(String[] args) {
//         int arr[] = { 2,4,3,6,2,9};
//         boolean isSorted = true;
//         for(int i = 1; i < arr.length; i++ ){
//             if(arr[i] < arr[i-1]){
//                 isSorted = false;
//                 break;
//             }
//         }
//         if(isSorted){
//             System.out.println("Array is sorted");
//         } else {
//             System.out.println("Array is not sorted");
//         }
//     }
// }


// left rotation of array by 1 place

// public class Array{
//     public static void main(String[] args) {
//         int arr[] = { 2,3,4,5,6,7,8};
//         int temp = arr[0];
//         for(int i = 1; i<arr.length;i++){
//             arr[i-1] = arr[i];
//         }
//         arr[arr.length-1] = temp;
//             for(int i = 0; i<arr.length;i++){
//                 System.out.print(arr[i]);
//             }
    

//     }
// }


// Left rotaion by K places

// public class Array{
//     public static void main(String[] args) {
//         int arr[] = {2,3,4,5,6,7,8,9};
//         int k = 4;
//         k = k % arr.length;
//         int[] temp = new int[k];
//         for(int i = 0; i < k; i++){
//             temp[i] = arr[i];
//         }
//         for(int i = k; i < arr.length; i++){
//             arr[i - k] = arr[i];
//         }
//         for(int i = 0; i < k; i++){
//             arr[arr.length - k + i] = temp[i];
//         }
//         // Print the rotated array
//         for(int i = 0; i < arr.length; i++){
//             System.out.print(arr[i] + " ");
//         }
    
//     }
// }

// move zeroes to the end of the array
// public class Array{
//     public static void main(String[] args) {
//         int arr[] = {2,4,0,8,0,0,5,0,2,3,0,6};
//         int j = 0;
//         // Move all non-zero elements to the front
//         for(int i = 0; i < arr.length; i++){
//             if(arr[i] != 0){
//                 arr[j++] = arr[i];
//             }
//         }
//         // Fill remaining positions with zeroes
//         while(j < arr.length){
//             arr[j++] = 0;
//         }
//         // Print the result
//         for(int i = 0; i < arr.length; i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
// }
/*
 * Move zeroes to the end of the array using HashMap (for demonstration).
 * Note: Using a HashMap is not optimal for this problem, but here's how you could do it.
 */

// public class Array {
//     public static void main(String[] args) {
//         int arr[] = {2,4,0,8,0,0,5,0,2,3,0,6};
//         HashMap<Integer, Integer> map = new HashMap<>();
//         int index = 0;
//         // Store non-zero elements with their new indices
//         for (int num : arr) {
//             if (num != 0) {
//                 map.put(index++, num);
//             }
//         }
//         // Fill the rest with zeroes
//         while (index < arr.length) {
//             map.put(index++, 0);
//         }
//         // Copy back to array and print
//         for (int i = 0; i < arr.length; i++) {
//             arr[i] = map.get(i);
//             System.out.print(arr[i] + " ");
//         }
//     }
// }

// linear search
// public class Array{
//     public static void main(String[] args) {
//         int arr[] = { 2,3,35,5,4};
//         int n = 1;
//         boolean found = false;
//         for(int i = 0; i < arr.length; i++){
//             if(arr[i] == n){
//                 System.out.println("Found your number at index " + i);
//                 found = true;
//                 break;
//             }
//         }
//         if(!found){
//             System.out.println("Not found");
//         }
//     }
// }

// missing number

// public class Array{
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,5,6,7,8};
//         int n = arr.length + 1; // Assuming one number missing in 1 to n
//         for(int i = 1; i <= n; i++){
//             boolean found = false;
//             for(int j = 0; j < arr.length; j++){
//                 if(arr[j] == i){
//                     found = true;
//                     break;
//                 }
//             }
//             if(!found){
//                 System.out.println(i);
//             }
//         }
//     }
// }


// public class Array{
//     public static void main(String[] args) {
//         int arr[] = { 1,1,1,1,1,1,1,1,1,1,0,0,1,0,1,1,1,1,1,0,1,1,1,0};
//         int maxOne = 0;
//         int count = 0;
//         for(int i = 0; i<arr.length; i++){
//             if(arr[i] == 1){
//                 count++;
//                 if(count>maxOne){
//                     maxOne = count;
//                 }
//             }
//             else {
//                 count = 0;
//             }
           
//         }
//         System.out.println(maxOne);
//     }
// }

