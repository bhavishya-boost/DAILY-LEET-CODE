class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        return (int) Arrays.stream(words).filter(w -> w.chars().allMatch(c -> allowed.indexOf(c) != -1)).count();
    }
}