class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length > 1) {
            Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
            ArrayList<ArrayList<Integer>> li = new ArrayList<ArrayList<Integer>>();

            li.add(new ArrayList<>(Arrays.asList(intervals[0][0], intervals[0][1])));

            for (int i = 1; i < intervals.length; i++) {
                ArrayList<Integer> last = li.get(li.size() - 1);

                if (last.get(1) >= intervals[i][0]) {
                    last.set(1, Math.max(intervals[i][1], last.get(1)));
                } else {
                    li.add(new ArrayList<>(Arrays.asList(intervals[i][0], intervals[i][1])));
                }
            }

            int[][] result = new int[li.size()][2];
            for (int i = 0; i < li.size(); i++) {
                result[i][0] = li.get(i).get(0);
                result[i][1] = li.get(i).get(1);
            }

            return result;
        } else {
            return intervals;
        }
    }
}