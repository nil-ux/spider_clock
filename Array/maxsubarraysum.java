public class maxsubarraysum {
    public static void printSubarraySum(int numbers[]){
        int currSum = 0;
        // Initialize maxsum to the smallest possible integer value
        int maxsum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            int start =i;
            for(int j=i;j<numbers.length;j++){
                int end =j;
               int currsum =0;
                for(int k=start;k<=end ;k++){
                    currsum += numbers[k];
                }
                System.out.print(currsum);
            if(maxsum < currSum){
                maxsum = currSum;
            }
        }
    }
        System.out.println("Max sum = " + maxsum);
    }
    public static void main(String[] args) {
        int numbers[] = {1,-2,6,-1,3};
        printSubarraySum(numbers);
    }
}
