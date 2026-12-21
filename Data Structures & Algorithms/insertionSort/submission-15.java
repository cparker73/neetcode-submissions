public class Solution 
{
    public static List<List<Pair>> insertionSort(List<Pair> pairs) 
    {   
        List<List<Pair>> result = new ArrayList<>(pairs.size());

        if (pairs.isEmpty()) return result;

        result.add(new ArrayList<>(pairs));

        for (int i = 1; i < pairs.size(); i++)
        {
            Pair pair = pairs.get(i);
            int j = i - 1;
            
            while (j >= 0 && pairs.get(j).key > pair.key)
            {
                pairs.set(j + 1, pairs.get(j));
                j--;
            }

            pairs.set(j + 1, pair);
            result.add(new ArrayList<>(pairs));
        }

        return result;
    }
}
