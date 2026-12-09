import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {

        // Create a HashSet
        HashSet<Integer> set = new HashSet<>();

        // Iterate through the array
        for (int num : nums) {

            // Check if number already exists
            if (set.contains(num)) {
                return true;
            }

            // Store the number
            set.add(num);
        }

        // No duplicates found
        return false;
    }
}