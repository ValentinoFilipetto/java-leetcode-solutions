package leetcode.solutions.medium.hashing;

import java.util.*;

/**
 * Pattern: Hashing
 * Time complexity: O(n^2) - Structurally O(n^2) as it traverses every cell, but technically O(1) since the board is always 9 x 9.
 * Space complexity: O(n^2) - O(1) since board is 9 x 9 in size.
 */

public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<String, Set<Character>> boxes = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];

                if (val == '.') continue;

                String boxKey = Arrays.toString(new int[]{ r / 3, c / 3 });

                if (rows.containsKey(r) && rows.get(r).contains(val) ||
                    cols.containsKey(c) && cols.get(c).contains(val) ||
                    boxes.containsKey(boxKey) && boxes.get(boxKey).contains(val)) return false;

                rows.computeIfAbsent(r, k -> new HashSet<>()).add(val);
                cols.computeIfAbsent(c, k -> new HashSet<>()).add(val);
                boxes.computeIfAbsent(boxKey, k -> new HashSet<>()).add(val);
            }
        }
        return true;
    }
}