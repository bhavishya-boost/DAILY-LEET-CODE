class Solution {
    public int finalValueAfterOperations(String[] operations) {
       return Arrays.stream(operations).mapToInt(op -> op.charAt(1) == '+' ? 1 : -1).sum(); 
    }
}