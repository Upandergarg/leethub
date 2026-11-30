
class Solution {
    class Node {
        Node links[] = new Node[2];

        boolean contain(int c) {
            return links[c] != null;
        }

        void put(int c, Node n) {
            links[c] = n;
        }

        Node get(int c) {
            return links[c];
        }
    }

    class trie {
        Node root;

        public trie() {
            root = new Node();
        }

        void insert(int n) {
            Node node = root;

            for (int i = 31; i >= 0; i--) {
                int bit = (n >> i) & 1;

                if (!node.contain(bit)) {
                    node.put(bit, new Node());
                }

                node = node.get(bit);
            }
        }

        int check(int n) {
            Node node = root;
            int ans = 0;

            for (int i = 31; i >= 0; i--) {
                int bit = (n >> i) & 1;
                int opposite = 1 - bit;

                if (node.contain(opposite)) {
                    ans = ans | (1 << i);
                    node = node.get(opposite);
                } else {
                    node = node.get(bit);
                }
            }

            return ans;
        }
    }

    public int findMaximumXOR(int[] nums) {
        trie t = new trie();

        for (int n : nums) {
            t.insert(n);
        }

        int max = 0;

        for (int n : nums) {
            max = Math.max(max, t.check(n));
        }

        return max;
    }
}
