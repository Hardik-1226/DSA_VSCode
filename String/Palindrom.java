package String;

// public class Palindrom {
//     public static void main(String[] args){
//         String str = "madam";
//         String rev = "";
//         for(int i = str.length()-1; i>=0; i--){
//             rev = rev + str.charAt(i);
//         }
//         if(str.equals(rev)){
//             System.out.println("Palindrom");
//         }else{
//             System.out.println("Not a Palindrom");
//         }
//     }
    
// }

public class Palindrom{
    public static void main(String[] args) {
        String str = "mada";
        boolean isPalindrom = true;
        int n = str.length();

        for(int i = 0; i<n; i++){
            if(str.charAt(i)!=str.charAt(n-i-1)){
                    isPalindrom = false;
                    break;
            }
            else{
                isPalindrom = true;
            }
        }
        System.out.println(isPalindrom);
    }
}
