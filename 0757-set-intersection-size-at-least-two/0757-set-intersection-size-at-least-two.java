class Solution {
    public int intersectionSizeTwo(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];
            }
            return b[0] - a[0];
        });

        int secondLast = -1;
        int last = -1;

        int count = 0;

        for (int[] interval : intervals) {

            int start = interval[0];
            int end = interval[1];

            // Already contains two selected numbers
            if (secondLast >= start) {
                continue;
            }

            // Contains only one selected number
            else if (last >= start) {

                secondLast = last;
                last = end;

                count++;
            }

            // Contains no selected numbers
            else {

                secondLast = end - 1;
                last = end;

                count += 2;
            }
        }

        return count;
    }
}
