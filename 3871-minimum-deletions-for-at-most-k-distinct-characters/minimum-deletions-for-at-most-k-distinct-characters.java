class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for(int i=0;i<s.length();i++){
            int index = s.charAt(i)-'a';
            freq[index]++;
        }
        int count = 0;
        int result = 0;
        Arrays.sort(freq);
        for(int i=0;i<freq.length;i++){
            if(freq[i] > 0){count++;}
        }

        for(int i=0;i<freq.length && count > k; i++){
            if(freq[i] > 0){
                result += freq[i];
                count--;
            }
        }
        return result;
    }
}