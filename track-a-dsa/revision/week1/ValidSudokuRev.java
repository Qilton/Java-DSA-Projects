package revision.week1;

import common.Assert;

/**
 * Week 1 Revision: Valid Sudoku (LeetCode 36)
 * Target: Single-pass O(1) check using rows/cols/boxes trackers (boolean[9][9]).
 */
public class ValidSudokuRev {
    public boolean isValidSudoku(char[][] board) {
        // TODO: Re-solve from scratch without peeking!
        return false;
    }

    public static void main(String[] args) {
        ValidSudokuRev sol = new ValidSudokuRev();

        char[][] validBoard = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        char[][] invalidSubBox = {
                {'8', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        Assert.check(sol.isValidSudoku(validBoard), true, "example 1 (valid)");
        Assert.check(sol.isValidSudoku(invalidSubBox), false, "example 2 (duplicate 8 in col & box)");
    }
}
