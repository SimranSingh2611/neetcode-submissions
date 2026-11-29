class PrefixTree {

    TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode currNode = root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (!currNode.children.containsKey(ch))
                currNode.children.put(ch, new TrieNode());
            
            currNode = currNode.children.get(ch);
        }
        currNode.isEnd = true;
    }
    
    public boolean search(String word) {
        TrieNode currNode = root;
        for(int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            if (!currNode.children.containsKey(ch))
                return false;
            
            currNode = currNode.children.get(ch);
        }
        return currNode.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode currentNode = root;
        for(int i=0; i<prefix.length(); i++) {
            char ch = prefix.charAt(i);
            if (!currentNode.children.containsKey(ch)) {
                return false;
            }
            currentNode = currentNode.children.get(ch);
        }
        return true;
    }

    class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEnd;

        TrieNode() {
            children = new HashMap<>();
            isEnd = false;
        }
    }
}
