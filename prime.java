import java.util.*;
class Main {
    public static boolean isprime(int n){
        if(n<=1){
            return false;
            
        }
        if(n==2){
            return true;
            
        }
        if(n%2==0){
            return false;
        }
        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                return false;
                
            }
           
            
        }
        return true;
    }
    public static int nonprime(int n1,int n2){
        int count=0;
        
        for(int i=n1;i<=n2;i++){
            int x=Integer.bitCount(i);
            if(!isprime(x)){
                count++;
                
            }
        }
        return count;
    }
    public static void main(String[] args) {
       Scanner scr=new Scanner(System.in);
       int n1=scr.nextInt();
       int n2=scr.nextInt();
       int res=nonprime(n1,n2);
       System.out.print(res);
    }
}
