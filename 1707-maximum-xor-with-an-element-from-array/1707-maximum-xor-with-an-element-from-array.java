class Solution {
    class Node {
        Node links[] = new Node[2];
        boolean isEnd = false;

        public Node() {

        }

        boolean contain(int i) {
            return links[i] != null;
        }

        void put(int c, Node n) {
            links[c] = n;
        }

        Node get(int c) {
            return links[c];
        }

        void setEnd() {
            isEnd = true;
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
            node.isEnd = true;

        }

        int check(int n) {

            Node node = root;

            int num = 0;
            for (int i = 31; i >= 0; i--) {
                int bit = (n >> i) & 1;
                int opposite = 1 - bit;

                if (node.contain(opposite)) {
                    num |= (1 << i);
                    node = node.get(opposite);
                } else {
                    node = node.get(bit);
                }

            }
            return num;

        }

    }

    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int[][] q = new int[queries.length][3];
        for (int i = 0; i < queries.length; i++) {
            q[i][0] = queries[i][0];
            q[i][1] = queries[i][1];
            q[i][2] = i;
        }
        //format the query shit.
        //means add index, and sort acc to ai in that
        Arrays.sort(q, (a, b) -> a[1] - b[1]);

        trie o = new trie();
        int j = 0;
        int max = -1;
        int[] ans = new int[queries.length];
        for (int i = 0; i < q.length; i++) {
            int xi = q[i][0];
            int ai = q[i][1];
            int ind = q[i][2];
            while (j < nums.length && nums[j] <= ai) {
                o.insert(nums[j]);
                j++;
            }
            if (j == 0)
                ans[ind] = -1;
            else
                ans[ind] = o.check(xi);
        }

        return ans;

    }
}