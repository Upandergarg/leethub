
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

    if (ch == '.') {
        for (Node next : node.links) {
            if (next != null && dfs(i + 1, next, word)) {
                return true;
            }
        }
        return false;
    }

    int idx = ch - 'a';

    if (node.links[idx] == null) return false;

    return dfs(i + 1, node.links[idx], word);
}
}
