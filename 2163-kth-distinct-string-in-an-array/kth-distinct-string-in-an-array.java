class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (String s : arr) {
            m.put(s, m.getOrDefault(s, 0) + 1);
        }

        List<String> al = new ArrayList<>();
        for (Map.Entry<String, Integer> e : m.entrySet()) {
            if (e.getValue() == 1) {
                al.add(e.getKey());
            }
        }

        if (k > al.size()) {
            return "";
        }
        return al.get(k - 1);
    }
}