import java.util.*;
public class Problem4 {
    public static void main(String[] args){
        int[] a={1,2,8,9,12,46,76,82,15,20,30};
        Map<Integer,Integer> m=new LinkedHashMap<>();
        for(int i=1;i<=9;i++){
            int c=0;
            for(int x:a) if(x%i==0) c++;
            m.put(i,c);
        }
        System.out.println(m);
    }
}
