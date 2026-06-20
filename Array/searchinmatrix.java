import java.util.*;
public class searchinmatrix {
    public static boolean search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j] == key){
                    System.out.print("Found at cell("  + i + "," + j +")");
                    return true;
                }
            }
        }
        System.out.print("key not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = new int [3][3];
        int n = matrix.length,m=matrix[0].length;
        System.out.print("Enter the matrix: ");
        Scanner sc = new Scanner (System.in);
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
          
        }
          search(matrix,  6);
          sc.close();
    }
    
}
