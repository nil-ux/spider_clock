import java.util.Scanner;

public class pyramidm1 {
         public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of triangle: ");
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            for(int j=1;j<=n-i;j++){ // spaces
               System.out.print("  ");
               
            }
            for(int j=1;j<=2*i-1;j++){ //starts
               System.out.print("*" +" "); 
               
            }
             System.out.println();
        }
    }
}
