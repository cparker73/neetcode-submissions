class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        Map<Integer, Integer> map = new HashMap<>();
        List<List<Integer>> bucket = new ArrayList<>(nums.length + 1);
        int[] topK = new int[k];

        // 1. Count the frequency of each number
        for (int num : nums)
        {
            map.put(num, map.getOrDefault(num, 0) + 1); //getOrDefault returns 0 if key does not exist
        }

        // 2. Initialize buckets with null placeholders
        for (int i = 0; i <= nums.length; i++)
        {
            bucket.add(null);
        }

        // 3. Group numbers by frequency
        for (int key : map.keySet()) //keySet returns all unique keys
        {
            int freq = map.get(key);

            if (bucket.get(freq) == null)
            {
                bucket.set(freq, new ArrayList<>());
            }

            bucket.get(freq).add(key);
        }

        // 4. Collect the k most frequent numbers
        int count = 0;

        for (int i = bucket.size() - 1; i > 0; i--)
        {
            if (bucket.get(i) == null) continue;

            for (int num : bucket.get(i))
            {
                topK[count++] = num;

                if (count == k) return topK;
            }
        }

        return topK;
    }
}
