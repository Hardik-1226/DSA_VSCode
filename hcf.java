public class hcf {
    public static void main(String[] args) {
        int n1 = 15;
        int n2 = 20;
        int gcdNum = 1;
        for(int i = 1; i<=Math.min(n1,n2); i++){
            if(n1%i==0 && n2%i==0){
                gcdNum = i;
            }
            
        }
        System.out.println(gcdNum);


        }
    
}
