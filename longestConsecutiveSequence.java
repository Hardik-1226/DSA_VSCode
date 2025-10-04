// import java.util.*;

// public class longestConsecutiveSequence{
//     public static void main(String[] args) { 
//         int[] nums = {100,200,201,203,202,204,206,205,207,208,5,6,1,3,2,4};
//         System.out.println(Longest(nums));

//     }
//     static int  Longest(int[] nums) {
//         Arrays.sort(nums);
//         int maxLen = 1;
//         int currLen = 1;

//         for(int i = 1; i<nums.length; i++){
//             if(nums[i]== nums[i-1]+1){
//                 currLen++;
//             }
//             else if(nums[i]!= nums[i-1]+1){

//                 currLen = 1;

//             }      

//             maxLen = Math.max(maxLen, currLen);
//         }
//           return maxLen;
//     }
// }

 import java.util.*;
 public class longestConsecutiveSequence{
    public static void main(String[] args) {
        int[] nums = {100,200,3,4,6,5,7,8};
        System.out.println(longest(nums));
        
    }

    public static int longest(int[] nums){
         HashSet<Integer> set = new HashSet<>();
         int maxLen = 0;
      
        
         for(int num : nums){
            set.add(num);
         }

         for(int num : set){
                if(!set.contains(num-1)){
                     int currLen = 1;
                    int currNum = num;

                    while(set.contains(currNum+1)){
                     currLen ++;
                     currNum ++;
                }
                 maxLen = Math.max(maxLen, currLen);
         }
                }
                
               
         return maxLen;

    }

 }