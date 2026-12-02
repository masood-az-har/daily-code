class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
     PriorityQueue<Integer> pq = new PriorityQueue<>();
     int travel = 0;
     for(int i=1;i<heights.length;i++){
        int curr = heights[i];
        int prev = heights[i-1];
        if(curr <= prev){
            travel++;
            continue;
        }else if(curr > prev){
            int diff = curr - prev;
            pq.offer(diff);
            if(pq.size() > ladders){
                bricks -= pq.poll();
            }

            if(bricks < 0){
                break;
            }
            travel++;
        }
     }
     return travel;
    }
}