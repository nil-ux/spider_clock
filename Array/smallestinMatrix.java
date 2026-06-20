import java.util.Scanner;

public class smallestinMatrix {
       public static void search(int matrix[][]){
        int min = matrix[0][0];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j] < min){
                    min = matrix[i][j];
               
                }
            }
        }  
             System.out.println("Smallest element in the matrix: " + min); 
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
          search(matrix);
          sc.close();
    }
    
}
