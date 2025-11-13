import java.util.Arrays;
public class linear2DArray {
    public static void main(String[] args) {
        int[][] nums ={
                {12, 23, 34},
                {10, 22, 30},
                {67, 33, 22}
        };
        int target = 33;
        int[] k = multiArray(nums, target);
        System.out.println(Arrays.toString(k));
    }
    static int[] multiArray(int[][] nums , int target){
        int val = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums[i].length; j++) {
                if(nums[i][j] == target){
                    val = nums[i][j];
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {-1, -1};
    }

}
