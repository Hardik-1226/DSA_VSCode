
//     public static void main(String[] args) {
//        int num = 12345678;
//         int lastDigit= 0;
//         int revNum = 0;
//         while(num>0){
//             lastDigit = num%10;
//            num =  num/10;
//           revNum = (revNum*10) + lastDigit ;
         
//         }
//          System.out.println(revNum);
//     }
    
// }


// Armstrong Number

// public class reverse{
//     public static void main(String[] args) {
//         int n = 371;
//         int original = n;
//         int sum = 0;
//         while(n>0){
//             int lastDigit = n%10;
//             sum = sum +(lastDigit*lastDigit*lastDigit);
//             n = n/10; 
//         }
//         if(sum == original){
//             System.out.println(" Armstrong number he");
//         }
//         else{
//             System.out.println(" not an armastrong number");
//         }
//     }
// }

// Print all divisors 

// public class reverse{
//     public static void main(String[] args) {
//         int n = 50;
//         for( int i = 1; i<=n; i++){
//             if( n%i == 0){
//             System.out.println(i + " is a divisor");
//             }
//         }
//     }
// }

// for prime number 

public class reverse{
    public static void main(String[] args) {
        int n = 373;
        int cnt = 0;
        for(int i = 1; i<n-1; i++){
            if(n%i == 0){
                cnt++;
            }
           
        }
         if(cnt <=1 ){
                System.out.println( n+" is a Prime number");
            }
            else
            {
                System.out.println("Not a prime number");
            }

        
    }
}