
class WordDictionary {

    class Node {
        Node links[] = new Node[26];
        boolean isEnd = false;

        boolean contain(int i) {
            return links[i] != null;
        }

        void put(int i, Node node) {
            links[i] = node;
        }

        Node get(int i) {
            return links[i];
        }
    }

    Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node temp = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (!temp.contain(idx)) {
                temp.put(idx, new Node());
            }

            temp = temp.get(idx);
        }

        temp.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(0, root, word);
    }

    boolean dfs(int i, Node node, String word) {

        if (i == word.length()) {
            return node.isEnd;
        }

        char ch = word.charAt(i);

        if (ch != '.') {
            int idx = ch - 'a';

            if (!node.contain(idx)) return false;

            return dfs(i + 1, node.get(idx), word);
        }

        // Wildcard: explore all possible characters
        for (int j = 0; j < 26; j++) {

            if (node.contain(j)) {
                if (dfs(i + 1, node.get(j), word)) {
                    return true;
                }
            }
        }

        return false;
    }
}
