class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            m.put(arr[i],m.getOrDefault(arr[i],0)+1);
        }  
        ArrayList<Integer> al = new ArrayList<>();
        al.addAll(m.values());
        Collections.sort(al);
        int result = al.size();
        for(int freq : al){
            if(k >= freq){
                k -= freq;
                result--;
            }
        }
        return result;
    }
}