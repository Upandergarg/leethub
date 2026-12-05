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

        public boolean check(String word) {

            Node node = root;

            for (int i = 0; i < word.length(); i++) {

                int index = word.charAt(i) - 'a';

                if (node.links[index] == null) {
                    return false;
                }

                node = node.links[index];
                if (node.flag != true)
                    return false;
            }

            return true;
        }

    }

    public String longestWord(String[] words) {
        Trie t= new Trie();
        for(int i=0; i<words.length; i++){
            t.insert(words[i]);

        }
        String ans="";
        for(int i=0; i<words.length; i++){
            if(t.check(words[i])){

                if (words[i].length() > ans.length() ||
    (words[i].length() == ans.length() &&
     words[i].compareTo(ans) < 0)) {

    ans = words[i];

                }
            }
        }
        return ans;
}}