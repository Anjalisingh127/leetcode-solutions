class Solution {
    public int maximumLength(String s) {

        int n = s.length();
        int maxLength = -1;

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                boolean special = true;

                for (int k = i + 1; k <= j; k++) {
                    if (s.charAt(k) != s.charAt(i)) {
                        special = false;
                        break;
                    }
                }

                if (special) {

                    String sub = s.substring(i, j + 1);

                    map.put(sub, map.getOrDefault(sub, 0) + 1);

                    if (map.get(sub) >= 3) {
                        maxLength = Math.max(maxLength, sub.length());
                    }
                }
            }
        }

        return maxLength;
    }
}
