import java.util.*;
public class sumofN {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = sc.nextInt();
        int sum =0;
        int i =1;
        while (i<=n) {
            sum = sum + i;
            i++;
        }
        System.out.println("sum is :" +sum);
         sc.close();
    }
    
}
