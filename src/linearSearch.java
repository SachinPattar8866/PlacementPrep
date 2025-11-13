public class linearSearch {
    public static void main(String[] args) {
        int[] number ={1, 23, 45, 12, 78, 56, 90};
        int target = 91;
        int ans = linear(number, target);
//        System.out.println(ans);
        if(ans != -1){
            System.out.println("Element is found at index: " + ans);
        }
        else{
            System.out.println("Element is not found in the array: ");
        }
    }
    static int linear(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
}
