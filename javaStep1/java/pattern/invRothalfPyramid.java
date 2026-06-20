public class invRothalfPyramid {
    public static void inverted_rotated_half_pyrramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=i;k++){
                    System.out.print("*");
                }
                 System.out.println(); 
            }
        }
    
    public static void main(String[] args) {
        inverted_rotated_half_pyrramid(4);
    }
    
}
