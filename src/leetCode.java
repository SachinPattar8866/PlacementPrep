
// calculate the numbers of digits in the array print total numbers that are even numbers
public class leetCode {
    public static void main(String[] args) {
    int[] nums = {12,345,2,6,7896};
        System.out.println(findNumbers(nums));
    }

    static int findNumbers(int[] nums){
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if(even(nums[i])){
                count++;
            }
        }
        return count;
    }
    static boolean even(int num){
        int NoOfdigits = digits(num);
        if(NoOfdigits % 2 == 0){
            return true;
        }
        return false;

    }
    static int digits(int num){
        int count = 0;
        while(num > 0){
            num /= 10;
            count++;
        }
        return count;
    }
}
