class Solution {
    public int numIdenticalPairs(int[] nums) {
       return (int) IntStream.range(0, nums.length).flatMap(i -> IntStream.range(i + 1, nums.length).filter(j -> nums[i] == nums[j])).count();
    }
}