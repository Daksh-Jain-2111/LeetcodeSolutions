import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Step 2: Process operations
        for (int i = 0; i < operations.length; i++) {

            int oldNum = operations[i][0];
            int newNum = operations[i][1];

            // Find the index of oldNum
            int index = map.get(oldNum);

            // Replace the number in the array
            nums[index] = newNum;

            // Update the HashMap
            map.remove(oldNum);
            map.put(newNum, index);
        }

        return nums;
    }
}