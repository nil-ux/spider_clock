import java.util.*;
public class butterfly {
    public static void butterflypattern(int n){
        for(int i =1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }   
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    for(int i=n;i>=1;i--){
        for(int j=1;j<=i;j++){
            System.out.print("*");
        }
        for(int k=1;k<=2*(n-i);k++){
            System.out.print(" ");
        }
        for(int j=1;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enetr thr no of lines:");
        int n = sc.nextInt();
        butterflypattern(n);
        sc.close();
    }
    
}
