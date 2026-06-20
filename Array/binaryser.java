import java.util.*;
public class binaryser {
    public static int binarySearch (int numbers[],int key){
        int start =0, end = numbers.length -1;
        while ( start <= end){
            int mid = (start + end )/2;
            if (numbers[mid] == key){
                return mid;
            }
            if (numbers[mid] <key){
                start = mid -1;
            }
            else {
                end = mid -1;
            }
        }
        return -1;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enetr the size of array :");
        int n = sc.nextInt();
        int numbers[] = new int [n];
        System.out.println("Enter the element of array :");
          for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Enter key to search :");
        int key = sc.nextInt();
        System.out.println("index for key is : " + binarySearch(numbers,key) );
        sc.close();
    }
    
}
