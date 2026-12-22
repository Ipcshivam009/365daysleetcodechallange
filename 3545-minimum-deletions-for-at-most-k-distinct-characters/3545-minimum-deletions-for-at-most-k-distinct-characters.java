class Solution {
    public int minDeletion(String s, int k) {

        //Frequency array
        int[] freq = new int[26];

        //Count characters
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        //Count distinct characters
        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        //Already within limit
        if (distinct <= k) {
            return 0;
        }

        //Store only non-zero frequencies
        int[] counts = new int[distinct];
        int index = 0;

        for (int f : freq) {
            if (f > 0) {
                counts[index++] = f;
            }
        }

        //Sort frequencies
        Arrays.sort(counts);

        //Delete smallest frequencies
        int deletions = 0;

        for (int i = 0; i < distinct - k; i++) {
            deletions += counts[i];
        }
        return deletions;
    }
}