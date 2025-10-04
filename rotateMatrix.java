import java.util.*;

public class rotateMatrix {
    public static void main(String[] args) {
         int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
        int n = arr.length;
        int m = arr[0].length;
        arr = rotate(arr, n, m);
        for(int i = 0; i<arr.length; i++){
            System.out.println(Arrays.toString(arr[i]));
        }
        
    }
    public static int[][] rotate(int[][] arr, int n , int m) {
       
        int[][] ans = new int[m][n];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                ans[j][n-1-i] = arr[i][j];
            }
        }

        return ans;
       
    }
}
