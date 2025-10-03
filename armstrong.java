public class armstrong {
    public static void main(String[] args) {
        int n = 9474;
        int sum = 0;
        int realNumber = n;
        int cnt = 0;
        int temp = n;
             

             
            while(temp != 0){
                cnt++;
                temp = temp/10;
            }

        while(n!=0){
            int lastDigit = n%10;
            
            sum = sum + (int)Math.pow(lastDigit,cnt);
            n = n/10;
           
            
        } 
        if(sum == realNumber){
            System.out.println("true");
        }
        else System.out.println("false");
        System.out.println(cnt);
    }
    
}
