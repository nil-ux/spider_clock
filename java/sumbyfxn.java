import java.util.*;
public class sumbyfxn {
    public static int calculatesum(int a , int b){
        return a+b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a :");
        int a = sc.nextInt();
        System.out.print("Enter b:");
        int  b = sc.nextInt();
        int sum = calculatesum(a ,b);
        System.out.println("sum =" + sum );
        sc.close();

    }
    
}
