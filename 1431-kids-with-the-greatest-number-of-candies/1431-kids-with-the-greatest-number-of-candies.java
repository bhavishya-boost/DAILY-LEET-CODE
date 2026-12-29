class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        return Arrays.stream(candies).mapToObj(c -> c + extraCandies >= Arrays.stream(candies).max().getAsInt()).toList();
    }
}