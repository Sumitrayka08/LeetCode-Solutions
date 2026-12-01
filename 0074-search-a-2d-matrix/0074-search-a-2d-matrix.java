
class Solution {

    public static boolean searchInrow(int[][] matrix, int target, int row) {

        int n = matrix[0].length;
        int st = 0, end = n - 1;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (target == matrix[row][mid]) {
                return true;
            }
            else if (target > matrix[row][mid]) {
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        int startrow = 0;
        int endrow = m - 1;

        while (startrow <= endrow) {

            int midrow = startrow + (endrow - startrow) / 2;

            if (target >= matrix[midrow][0] &&
                target <= matrix[midrow][n - 1]) {

                return searchInrow(matrix, target, midrow);
            }
            else if (target > matrix[midrow][n - 1]) {
                startrow = midrow + 1;
            }
            else {
                endrow = midrow - 1;
            }
        }

        return false;
    }
}
