public class linearSearchInRange {
    public static void main(String[] args) {
        int[] arr = {1, 34, 56, 22, 78, 10, 12};
        int target = 10;
        int ans = range(arr, target, 1, 5);
        if(ans != -1){
            System.out.println("Element is found in the range " + ans);
        }
        else{
            System.out.println("Element is not found in the range of the array");
            }
    }
    static int range(int[] arr, int target, int start, int end){
        if(arr.length == 0){
            return -1;
        }
        for(int i = start; i <= end; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
}

