class KthLargest 
{
    private int k;
    private PriorityQueue<Integer> pq;

    public KthLargest(int k, int[] nums) 
    {
        this.k = k;
        pq = new PriorityQueue<>();

        for (int n : nums)
        {
            pq.add(n);
            if (pq.size() == k + 1) pq.remove();
        }
    }

    public int add(int val) 
    {
        if (pq.size() < k) pq.add(val);
        else if (pq.peek() < val)
        {
            pq.remove();
            pq.add(val);
        }

        return pq.peek();    
    }
}
