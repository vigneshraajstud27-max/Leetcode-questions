class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int total=0;

        int freq[] = new int[26];

        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;
        }

        for(int i=0;i<chars.length();i++){
            total+=Math.min(freq[chars.charAt(i)-'a'],limits[i]);
        }

        return total;
    }
}