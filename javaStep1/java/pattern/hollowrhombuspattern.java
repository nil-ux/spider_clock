import java.util.*;
public class hollowrhombuspattern {
    public static void hollow_rhombus(int n){
        for(int i=1;i<=n;i++){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //staarts
            for(int k=1;k<=n;k++){
                if(k==1 || k==n ||i==1|| i==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the no of lines:");
        int n = sc.nextInt();
        hollow_rhombus(n);
        sc.close();
    }
    
}
