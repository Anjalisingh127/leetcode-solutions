class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

        int[] buckets = new int[1001];

        for (int[] box : boxTypes) {
            buckets[box[1]] += box[0];
        }

        int totalUnits = 0;

        for (int units = 1000; units >= 1 && truckSize > 0; units--) {

            int boxes = Math.min(buckets[units], truckSize);

            totalUnits += boxes * units;

            truckSize -= boxes;
        }

        return totalUnits;
    }
}
