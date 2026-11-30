class WordDictionary {
    private TriesNode root = new TriesNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
        TriesNode cur = root;
        for(char c: word.toCharArray()) {
            cur.children.computeIfAbsent(c, k-> new TriesNode());
            cur = cur.children.get(c);
            cur.val = c;
            
        }
        cur.end = true;
    }

    public boolean search(String word) {
        return searchNode(root, word);
    }

    public boolean searchNode(TriesNode rot, String word) {
        TriesNode cur = rot;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (cur.children.containsKey(c)) {
                cur = cur.children.get(c);
            } else if (word.charAt(i) == '.'){
                String sub = word.substring(i+1);
                for (TriesNode node: cur.children.values()) {
                    if (searchNode(node, sub)) {
                        return true;
                    }
                }
                return false;
            } else {
                return false;
            }
        }
        return cur.end;
    }
}
class TriesNode {
    public Map<Character, TriesNode> children = new HashMap<>();
    public char val;
    public boolean end;
}
