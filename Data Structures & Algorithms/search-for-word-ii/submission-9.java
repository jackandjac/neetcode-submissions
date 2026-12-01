class Solution {
    private int[][] dirs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private TriesNode root = new TriesNode();
    public List<String> findWords(char[][] board, String[] words) {
        
        for (String word : words) {
            TriesNode cur = root;
            for (char c : word.toCharArray()) {
                cur.children.computeIfAbsent(c, k -> new TriesNode());
                cur = cur.children.get(c);
                cur.val = c;
            }
            cur.word = word;
        }
        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (root.children.containsKey(board[i][j])) {
                    backtrack(i, j, board, root.children.get(board[i][j]), res);
                }
            }
        }
        return res;
    }
    private void backtrack(int r, int c, char[][] board, TriesNode node, List<String> list) {
        if (node.word != null) {
            list.add(node.word);
            node.word = null;
        }
        char backup = board[r][c];
        board[r][c] = '#';
        for (int i = 0; i < dirs.length; i++) {
            int nr = dirs[i][0] + r;
            int nc = dirs[i][1] + c;
            if (nr < 0 || nr >= board.length || nc < 0 || nc >= board[0].length
                || board[nr][nc] == '#' || !node.children.containsKey(board[nr][nc])) {
                continue;
            }

            TriesNode nexNode = node.children.get(board[nr][nc]);
            backtrack(nr, nc, board, nexNode, list);
        }
        board[r][c] = backup;
    }
}
class TriesNode {
    public Map<Character, TriesNode> children = new HashMap<>();
    public char val;
    public String word;
    public TriesNode() {}
}
