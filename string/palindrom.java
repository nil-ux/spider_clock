import java.util.*;
public class palindrom {
    public static boolean ispalindrom(String str){
        for(int i=0;i<str.length()/2;i++){
            int n = str.length();
            if(str.charAt(i) != str.charAt(n-1-i)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the string :");
        String str = sc.nextLine();
        System.out.println(ispalindrom(str));
        sc.close();
    }
    
}
