class Solution {
    public int maximumUnits(int[][] arr, int truck) {
        Arrays.sort(arr,(a,b) -> Integer.compare(b[1], a[1]));
        int result = 0;
        for(int i=0;i<arr.length;i++){
            int units = arr[i][1];
            int boxes = Math.min(arr[i][0],truck);
            truck -= boxes;

            result += boxes*units;
        }
        return result;
    }
}