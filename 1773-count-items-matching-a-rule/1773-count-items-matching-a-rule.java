class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        return (int) items.stream().filter(i -> i.get(ruleKey.equals("type") ? 0 : ruleKey.equals("color") ? 1 : 2).equals(ruleValue)).count();
    }
}