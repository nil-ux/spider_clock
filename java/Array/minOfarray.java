

import java.util.Scanner;

public class minOfarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of array:");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.print("Enter element of array:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int min = arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("Minimum element of array is: " + min);
    }
    
}
