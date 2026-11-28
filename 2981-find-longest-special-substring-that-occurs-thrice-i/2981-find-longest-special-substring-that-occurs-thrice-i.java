class Solution {
    public int maximumLength(String s) {

        Map<String, Integer> map = new HashMap<>();

        int n = s.length();
        int i = 0;

        while (i < n) {

            char ch = s.charAt(i);
            int count = 0;

            while (i < n && s.charAt(i) == ch) {
                count++;
                i++;
            }

            for (int len = 1; len <= count; len++) {

                String key = ch + "_" + len;

                map.put(key, map.getOrDefault(key, 0)
                              + (count - len + 1));
            }
        }

        int ans = -1;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() >= 3) {

                String key = entry.getKey();

                int len = Integer.parseInt(
                    key.substring(key.indexOf('_') + 1)
                );

                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}
