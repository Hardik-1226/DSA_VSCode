// public class pattern {

//     public static void main(String[] args) {
//         int start = 1;
//         int n = 5;
//         for(int i = 0; i <n; i++){
//             if(i%2 ==0){
//                 start = 1;
//             }else {
//                 start = 0;
//             }
//             for(int j = 0; j<=i;j++){
//                 System.out.print(start);
//                 start = 1-start;
//             }
//             System.out.println("\n");

//         }
//     }
    
// }

// public class pattern{
//     public static void main(String[] args) {
//         int n = 5;
//         int space = 2*(n-1);
//         for( int i = 1; i <=n; i++){
//             // for number
//             for(int j = 1; j<=i; j++){
//                 System.out.print(j);
//             }
//             // space
//             for(int j = 1; j<=space; j++){
//                 System.out.print(" ");
//             }
//             // for number
//             for(int j = i; j >= 1; j--){
//                 System.out.print(j);
//             }
//             System.out.print("\n");
//             space -= 2;
//     }
// }
// }
// public class pattern{
//      public static void main(String[] args) {
//          int n = 5;
//          int num = 1;
//          for(int i = 1; i<= n; i++){
//                 for(int j = 1; j<=i ; j++ ){
//                     System.out.print(num + " ");
//                     num = num +1;


//                 }
//                 System.out.print("\n");
//          }
//      }
    
// }

// public class pattern{
//     public static void main(String[] args) {
//         int n = 5;
       
//         for(int i = 1; i <=n; i++){
//             for(char ch = 'A'; ch<='A' +i;ch++){
//                 System.out.print(ch);
              
//             }
//             System.out.print("\n");

//         }

//     }
// }

// public class pattern{
//     public static void main(String[] args) {
//         int n = 5; 
//         for (int i = 0; i<=n; i++){
//             for( char ch = 'A'; ch<= 'A' +( n -i-1); ch ++ ){
//                 System.out.print(ch);
//             }
//             System.out.print("\n");
//         }
//     }
// }




// 1st Pattern

// public class pattern{
//     public static void main(String[] args) {
//         int n = 6;
//         for( int i = 0; i<n; i++){
//             for( int j = 0; j <n; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }

// 2nd pattern

// public class pattern{

//     public static void main(String[] args) {
//         int n = 5; 
//         for( int i =0; i<n;i++){
//             for(int j = 0; j<i;j++){
//                 System.out.print("*"+ " ");
//             }
//             System.out.println();
//         }
//     }
// }



// 3rd pattern

// public class pattern{
//     public static void main(String[] args) {
//         int n = 6;
//         for( int i = 0; i<n; i++){
//             for(int j = 0; j<i; j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }

// 4th pattern

//  class pattern{
//     public static void main(String[] args) {
//         int n = 6;
//         for( int i = 0; i<n; i++){
//             for(int j = 0; j<i; j++){
//                 System.out.print(i);
//             }
//             System.out.println();
//         }
//     }
// }

// 5th pattern
// public class pattern{
//     public static void main(String[] args) {
//         int n = 6;
//         for(int i =0; i<n; i++){
//             for( int j = n-i; j >=1 ; j-- ){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// 
//6th pattern
// public class pattern{
//     public static void main(String[] args) {
//         int n = 6;
//         for(int i =0; i<n; i++){
//             for( int j = n-i; j >=1 ; j-- ){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }


//7th pattern
//  public class pattern{
//     public static void main(String[] args) {
//         int n = 5;

//         for(int i =0; i<n;i++){
//             for(int j = 0; j<n-i-1; j++ ){
//                 System.out.print(" ");
//             }
//             for(int j = 0; j<2*i+1; j++){
//                 System.out.print("*");
//             }
//             for(int j = 0; j<n-i-1; j++ ){
//                 System.out.print(" ");
//             }
//              System.out.println();
//         }
   
//     }
//  }


