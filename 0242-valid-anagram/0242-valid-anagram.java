class Solution {
    public boolean isAnagram(String s, String t) {

        // converting string into individual char
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        // sorting both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // comparing both arrays
        return Arrays.equals(arr1, arr2);
    }
}