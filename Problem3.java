import java.util.*;
public class Problem3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c=n%2==0?n/2:n/2+1;
        for(int i=0;i<c;i++) System.out.print((2*i+1)+(i<c-1?", ":""));
    }
}
