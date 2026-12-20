class Solution {
    public void nextPermutation(int[] nums) {
        // 1,2,3 -> 1,3,2 -> 2,1,3

        // 131421 -> 132411

        int pivot = -1;
        for (int i = nums.length - 2; i >= 0; i--){
            if (nums[i] < nums[i + 1]){
                pivot = i;
                break;
            }
        }
        if (pivot == -1){
            Arrays.sort(nums);
            return;
        }
        int pivotNum = nums[pivot];
        int swapIdx = -1;
        for(int i = nums.length - 1; i > pivot; i--){
            if (nums[i] > pivotNum){
                swapIdx = i;
                break;
            }
        }
        swap(nums, pivot, swapIdx);
        reverse(nums, pivot + 1, nums.length - 1);
        


    }
    public void swap(int[] arr, int i, int j){
        int a = arr[i];
        int b = arr[j];
        int tmp = a;
        arr[i] = b;
        arr[j] = tmp;
    }
    public void reverse(int[] arr, int i, int j){
        int left = i;
        int right = j;
        while (left < right){
            swap(arr, left, right);
            left++;
            right--;
        }
    }
}