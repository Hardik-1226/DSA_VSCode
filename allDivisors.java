public class allDivisors{
    public static void main(String[] args) {
        int n = 15;
        int cnt = 0;
      
       
        for(int i = 1; i<n; i++){
            if(n%i==0){
                    System.out.print(i+ ", ");
                    cnt++;
            }
        }
        System.out.println("Total are = " + cnt);

    }
}