import java.util.*;
public class binTodec {
    public static void binTodec(int binNum){
        int  mynum = binNum;
        int pow =0;
        int decNum =0;

        while (binNum> 0){
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int) Math.pow(2,pow));
            pow ++;
            binNum = binNum /10;
        }
        System.out.println("Decimal of " + mynum + " is :" + decNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the binary number :");
        int binNum = sc.nextInt();
        binTodec(binNum);
        sc.close();
    }
    
}
