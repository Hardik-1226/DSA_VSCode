
// Count of numbers
// public class basic_math {
//     public static void main(String[] args) {
//         int num = 1560878686;
//         int cnt = 0;
//         while(num>0){
//                 // int lastDigit = num%10;
//                 //  System.out.println(lastDigit)
//                 cnt = cnt +1;
//                  num = num/10;
//         }
//        System.out.println(cnt);
//     }
// }


// reverse of a number
public class basic_math{
    public static void main(String[] args) {
        int num = 89832;
        int revNum = 0;

        while(num>0){
           int lastDigit = num%10;

           
           revNum = (revNum*10) + lastDigit;
           num = num/10;
        }
        System.out.println(revNum);


    }
}
