import java.util.*;
public class stringBasic {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enetr a string :");
        String str = sc.nextLine();
        System.out.println("The length of the string is :" + str.length());
        System.out.println("The string is :" + str);
        sc.close();

    }
    
}
