import java.util.*;
public class halfpyramidNumber {
    public static void inverted_half_Pyramid_withnumber(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a numner :");
        int n = sc.nextInt();
        inverted_half_Pyramid_withnumber(n);
         sc.close();
    }
    
}
