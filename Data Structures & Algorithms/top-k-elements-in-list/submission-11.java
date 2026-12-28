class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        //1. Create a map that stores the frequency of each number
        //2. Create a bucket array that groups numbers by frequency

        HashMap<Integer, Integer> map = new HashMap<>();
        List<List<Integer>> bucket = new ArrayList<>(nums.length + 1);
        int[] topK = new int[k];

        for (int i = 0; i < nums.length; i++)
        {
            Integer key = nums[i];
            Integer freq = map.get(key);

            if (freq != null) map.put(nums[i], ++freq);
            else map.put(nums[i], 1);
        }

        //Initialize bucket with empty lists to prevent null pointer exceptions
        for (int i = 0; i < nums.length + 1; i++)
        {
            bucket.add(new ArrayList<>());
        }

        Set<Integer> keySet = map.keySet(); //Returns set of all unique keys
        for (Integer key : keySet) //key is nums[i]
        {
            Integer freq = map.get(key);
            List<Integer> groupByFreq = bucket.get(freq);

            groupByFreq.add(key);
        }

        int count = 0;
        for (int i = bucket.size() - 1; i >= 0; i--)
        {
            for (int j = 0; j < bucket.get(i).size(); j++)
            {
                if (count == k) break;
                topK[count] = bucket.get(i).get(j);

                count++;
            }
        }

        return topK;
    }
}
