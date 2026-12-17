class Solution {
    public String foreignDictionary(String[] words) {
        // Topological sort
        Map<Character, Integer> indegree = new HashMap<>();
        Map<Character, List<Character>> adj = new HashMap<>();

        // Step 1. Build indegree and adj list.
        for (String word : words) {
            for (char character : word.toCharArray()) {
                indegree.put(character, 0);
                adj.put(character, new ArrayList<Character>());
            }
        }

        for(int i=0; i<words.length-1; i++) {
            String s1 = words[i];
            String s2 = words[i+1];

            if (s1.length() > s2.length() && s1.startsWith(s2)) {
                return "";
            }

            // We do not want to go past the shorter string bcoz there will be nothing to comapre with in the shorter one.
            for(int j=0; j<Math.min(s1.length(), s2.length()); j++) {
                char ch1 = s1.charAt(j);
                char ch2 = s2.charAt(j);

                // ch1 -> ch2 = linkage
                if (ch1 != ch2) {  
                    indegree.put(ch2, indegree.get(ch2) + 1);
                    adj.get(ch1).add(ch2);
                    break; // we just care about the first point of difference. When found, just break after it!
                }
            }
        }

        // Step 2. Add nodes with 0 indegree to the queue.
        Queue<Character> q = new LinkedList<>();
        for (Map.Entry<Character, Integer> entry : indegree.entrySet()) {
            if (entry.getValue() == 0)
                q.add(entry.getKey());
        }

        StringBuilder out = new StringBuilder();

        // Step 3. Traverse the queue and reduce indegree by 1 for each of its children. When indegree reaches 0, add it to the q. 
        // NOTE: Whenever the indegree is 0, always add it to the q. 
        while(!q.isEmpty()) {
            Character node = q.poll();
            out.append(node);

            List<Character> children = adj.get(node);
            for(Character child : children) {
                indegree.put(child, indegree.get(child)-1);
                if (indegree.get(child) == 0)
                    q.add(child);
            }
        }

        // For cycle detection.
        if (out.length() != indegree.size())
            return "";
        
        return out.toString();
    }
}