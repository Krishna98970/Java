public class factorial {
   public static void main(String[] args){
    long n=50;
    long fact=1;
    for(long i=1;i<=n;i++){
        fact=fact*i;
    }
    System.out.print(fact);
   }
}
