public class ans {
    public static void main(String[] args) {
                Integer num[] = { 2,3,4,5};
                Integer[] pr = new Integer[num.length];
                int n = num.length;
                for (int i = 0; i < n; i++) {
                    int prod = 1;
                    for(int j = 0; j < n; j++){
                        if(i != j){
                            prod *= num[j];
                        }
                    }
                    pr[i] = prod;
                }
                // Print the result
                for (int val : pr) {
                    System.out.print(val + " ");
                }
            }
        }
  