import java.util.ArrayList;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> traverse = new ArrayList<>();
        int top = 0, left = 0, bottom = matrix.length - 1, right = matrix[0].length - 1;
        while (left <= right && top <= bottom) {
        
        for (int i = left; i <= right; i++) {
            traverse.add(matrix[top][i]);
        }
        top++;
        for (int i = top; i <= bottom; i++) {
            traverse.add(matrix[i][right]);
        }
        right--;
        if (top <= bottom) {
            for (int i = right; i >= left; i--)
                traverse.add(matrix[bottom][i]);
            bottom--;
        }
        if (left <= right) {
            for (int i = bottom; i >= top; i--)
                traverse.add(matrix[i][left]);
            left++;
        }
        }
        return traverse;
    }
}