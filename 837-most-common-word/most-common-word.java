class Solution {
    public String mostCommonWord(String s, String[] banned) {
        HashMap<String, Integer> map = new HashMap<>();

        s = s.toLowerCase().replaceAll("[^a-z ]", " ");

        for (String x : s.split(" ")) {
            if (x.isEmpty()) continue;
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        HashSet<String> set = new HashSet<>();
        for (String x : banned) {
            set.add(x);
        }

        String ans = "";
        int max = 0;

        for (String x : map.keySet()) {
            if (!set.contains(x) && map.get(x) > max) {
                max = map.get(x);
                ans = x;
            }
        }

        return ans;
    }
}