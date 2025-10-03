import java.util.*;
public class union {
    public static void main(String[] args) {
        int arr1[] = {1,2,3,5,6};
        int arr2[] = {4,7,8};
        int n = arr1.length;
        int m = arr2.length;
        Set<Integer> Unionset = new HashSet<>();

        for(int i = 0 ; i <n; i++){
            Unionset.add(arr1[i]);
        }
        for(int i = 0; i <m; i++){
            Unionset.add(arr2[i]);
        }
        System.out.println(Unionset);


    }
}
