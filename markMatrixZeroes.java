// public class markMatrixZeroes {
//     public static void main(String[] args) {
//         int[][] arr = {{1,1,1},{1,0,1},{1,1,1}};
//         int n = arr.length;
//         int m = arr[0].length;

//         zeroes(arr, n, m);

//         // print result
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static void zeroes(int[][] arr, int n, int m) {
//         // Step 1: mark rows and cols
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 if (arr[i][j] == 0) {
//                     markRow(arr, i, m);
//                     markCol(arr, j, n);
//                 }
//             }
//         }

//         // Step 2: replace -1 with 0
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < m; j++) {
//                 if (arr[i][j] == -1) {
//                     arr[i][j] = 0;
//                 }
//             }
//         }
//     }

//     public static void markRow(int[][] arr, int i, int m) {
//         for (int j = 0; j < m; j++) {
//             if (arr[i][j] != 0) {
//                 arr[i][j] = -1;
//             }
//         }
//     }

//     public static void markCol(int[][] arr, int j, int n) {
//         for (int i = 0; i < n; i++) {
//             if (arr[i][j] != 0) {
//                 arr[i][j] = -1;
//             }
//         }
//     }
// }


