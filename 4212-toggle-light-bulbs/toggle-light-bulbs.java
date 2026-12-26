class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> al = new ArrayList<>();
        Map<Integer,Integer> h = new TreeMap<>();
        for(int i=0;i<bulbs.size();i++){
            h.put(bulbs.get(i),h.getOrDefault(bulbs.get(i),0)+1);
        }

        for(Map.Entry<Integer,Integer> e : h.entrySet()){
            if(e.getValue() % 2 == 1){
                al.add(e.getKey());
            }
        }
        return al;
    }
}