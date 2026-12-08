class Solution {
    public int countConsistentStrings(String allowed, String[] words) {

        return (int) Arrays.stream(words)
            .filter(word -> {
                for (char c : word.toCharArray()) {
                    if (allowed.indexOf(c) == -1)
                        return false;
                }
                return true;
            })
            .count();
    }
}