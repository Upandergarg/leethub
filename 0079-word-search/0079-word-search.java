class Solution {

    public boolean dfs(int i, int j, int index, char[][] board, String word) {

        // All characters matched
        if (index == word.length())
            return true;

        // Boundary check
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length)
            return false;

        // Character mismatch or already visited
        if (board[i][j] == '#' || board[i][j] != word.charAt(index))
            return false;

        char ch = board[i][j];
        board[i][j] = '#';

        boolean found =
                dfs(i - 1, j, index + 1, board, word) ||
                dfs(i + 1, j, index + 1, board, word) ||
                dfs(i, j - 1, index + 1, board, word) ||
                dfs(i, j + 1, index + 1, board, word);

        // Backtracking
        board[i][j] = ch;

        return found;
    }

    public boolean exist(char[][] board, String word) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (dfs(i, j, 0, board, word))
                    return true;
            }
        }

        return false;
    }
}