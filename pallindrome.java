public class pallindrome {
    public static void main(String [] args){
        int n=1234;
        int res=0;
        int temp=n;
        while(temp>0){
            int digit=temp%10;
            res=res*10+digit;
            temp=temp/10;
        }
        System.out.print(res);
    }
    
}
