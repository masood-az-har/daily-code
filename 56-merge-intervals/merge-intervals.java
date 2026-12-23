class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> al = new ArrayList<>();
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
        al.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int [] current = al.get(al.size()-1);
            int currentEnd = current[1];
            int nextStart = intervals[i][0];
            if(currentEnd >= nextStart){
                current[1] = Math.max(currentEnd,intervals[i][1]);
            }else{
                al.add(intervals[i]);
            }
        }

        int result[][] = al.stream().toArray(int[][]::new);

        return result;
        }
}