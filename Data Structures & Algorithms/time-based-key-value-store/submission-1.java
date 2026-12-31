// TC: O(1) amortized per set(), O(log m) per get() where m = writes for that key
// SC: O(N) total across all stored entries; O(1) auxiliary space during get()
class TimeMap {

    // Parallel lists per key: index i in keyToValues corresponds to index i in keyToTimestamp.
    // Because set() timestamps are strictly increasing, each key's timestamp list stays sorted!
    Map<String, List<String>> keyToValues;
    Map<String, List<Integer>> keyToTimestamp;

    public TimeMap() {
        keyToValues = new HashMap<>();
        keyToTimestamp = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        keyToValues.putIfAbsent(key, new ArrayList<>());
        keyToValues.get(key).add(value);

        keyToTimestamp.putIfAbsent(key, new ArrayList<>());
        keyToTimestamp.get(key).add(timestamp);
    }

    public String get(String key, int timestamp) {
        List<Integer> list = keyToTimestamp.get(key);
        if (list == null) {
            return "";
        }

        // Need to return value at index - valid min = 0, valid max = m - 1 ("no answer" is possible -> Case 1)
        // Predicate = condition(i): list.get(i) <= timestamp
        // TTTTTTFFFFF - timestamps increase, so <= timestamp holds for a prefix; need LAST true. Hence maximization.
        // lo = min - 1 = -1 (virtual True), hi = max + 1 = list.size() (virtual False); answer is at lo.
        int lo = -1;
        int hi = list.size();

        while (lo + 1 < hi) {
            int mid = lo + (hi - lo) / 2;

            if (list.get(mid) <= timestamp) {
                lo = mid; // Valid write <= query time; push lo right to look for a later valid write.
            } else {
                hi = mid; // Timestamp is too late (> query time); pull hi left.
            }
        }

        // If lo stayed at -1, every recorded timestamp was > query timestamp (no qualifying write).
        return lo == -1 ? "" : keyToValues.get(key).get(lo);
    }
}