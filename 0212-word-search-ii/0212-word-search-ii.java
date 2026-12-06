class Solution {
    class Trie {

        class Node {
            Node[] links = new Node[26];
            boolean flag = false;
        }

        Node root;

        public Trie() {
            root = new Node();
        }

        public void insert(String word) {

            Node node = root;

            for (int i = 0; i < word.length(); i++) {

                int index = word.charAt(i) - 'a';

                if (node.links[index] == null) {
                    node.links[index] = new Node();
                }

                node = node.links[index];
            }

            node.flag = true;
        }

      public  void dfs(int i, int j, char[][] board, ArrayList<String> ans, Node node, String s) {
            //cheing boundry
            if (i < 0 || j < 0 ||
                    i >= board.length || j >= board[0].length)
                return;

            //checking visted cells
            if (board[i][j] == '#')
                return;

            //checking exist or not
            int ind = board[i][j] - 'a';
            if (node.links[ind] == null)
                return;
            Node next = node.links[ind];

            //adding ans
            s += board[i][j];

            if (next.flag){
                 ans.add(s);
                 next.flag=false;
            }
               

            //deleteing
            char ch = board[i][j];
            board[i][j] = '#';

            //dfs
            dfs(i, j - 1, board, ans, next, s);
            dfs(i, j + 1, board, ans, next, s);
            dfs(i - 1, j, board, ans, next, s);
            dfs(i + 1, j, board, ans, next, s);

            //backtraking
            board[i][j] = ch;
        }

    }

    public List<String> findWords(char[][] board, String[] words) {
        Trie t = new Trie();
        for (String s : words) {
            t.insert(s);
        }

        ArrayList<String> ans = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                t.dfs(i, j, board, ans, t.root,"");
            }
        }
       
        return ans;

    }
}