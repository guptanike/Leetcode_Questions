class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                matrix[r][c] += matrix[r][c - 1];
            }
        }
        for (int c1 = 0; c1 < cols; c1++) {
            for (int c2 = c1; c2 < cols; c2++) {
                HashMap<Integer, Integer> sumCount = new HashMap<>();
                sumCount.put(0, 1);
                int currentSum = 0;
                for (int r = 0; r < rows; r++) {
                    currentSum += matrix[r][c2] - (c1 > 0 ? matrix[r][c1 - 1] : 0);
                    count += sumCount.getOrDefault(currentSum - target, 0);
                    sumCount.put(currentSum, sumCount.getOrDefault(currentSum, 0) + 1);
                }
            }
        }
        return count;
    }
}