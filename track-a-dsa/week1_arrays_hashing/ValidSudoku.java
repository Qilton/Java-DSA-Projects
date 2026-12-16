package week1_arrays_hashing;

import common.Assert;

import java.util.HashSet;

/**
 * Day 5 - NeetCode 150: Valid Sudoku (LeetCode 36)
 * Determine if a 9 x 9 Sudoku board is valid. Only the filled cells need to be validated:
 * 1. Each row must contain the digits 1-9 without repetition.
 * 2. Each column must contain the digits 1-9 without repetition.
 * 3. Each of the nine 3 x 3 sub-boxes must contain the digits 1-9 without repetition.
 */
public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        // TODO: Implement from scratch (no AI!)

        HashSet<Character> cols = new HashSet<>();

        //row check
        for(int i=0;i<9;i++){
            HashSet<Character> rows = new HashSet<>();
            for(int j=0;j<9;j++){
                if (board[i][j] == '.') continue;
                if(!rows.add(board[i][j])) {
                   return false;
                }
            }
        }

        //column check
        for(int i=0;i<9;i++){
            HashSet<Character> rows = new HashSet<>();
            for(int j=0;j<9;j++){
                if (board[j][i] == '.') continue;
                if(!rows.add(board[j][i])) {
                    return false;
                }
            }
        }

        //3x3 check
        for(int i=0;i<9;i+=3){
            for(int j=0;j<9;j+=3){
                HashSet<Character> box = new HashSet<>();
                for(int dr=0;dr<3;dr++){
                    for(int dc=0;dc<3;dc++){
                        if (board[i+dr][j+dc] == '.') continue;
                        if(!box.add(board[i+dr][j+dc])){
                            return false;
                        }
                    }

                }

            }
        }


        return true;
    }

    public static void main(String[] args) {
        ValidSudoku sol = new ValidSudoku();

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
