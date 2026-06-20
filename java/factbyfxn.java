import java.util.*;
public class factbyfxn {
    public static int calculatethefactorial(int n){
        int fact =1;
        for (int i =1;i<=n;i++){
            fact = fact * i;
        }
        return fact;
    }
    public static void main(String[] args) {
        System.out.print("Enter the no :");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int fact = calculatethefactorial(n);
        System.out.print("Fatorial is :" + fact);
        sc.close();

    }
    
}
