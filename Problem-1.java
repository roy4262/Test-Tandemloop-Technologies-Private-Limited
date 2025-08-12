import java.util.*;

class Calc {
    double a,b;
    String op;
    Calc(double a,double b,String op){this.a=a;this.b=b;this.op=op.toLowerCase();}
    String res(){
        switch(op){
            case "add": return String.valueOf(a+b);
            case "subtract": return String.valueOf(a-b);
            case "multiply": return String.valueOf(a*b);
            case "divide": return b!=0?String.valueOf(a/b):"Error";
            default: return "Invalid";
        }
    }
}

public class Problem1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        sc.nextLine();
        String op=sc.nextLine();
        Calc c=new Calc(a,b,op);
        System.out.println(c.res());
    }
}
