class KthLargest 
{
    private int k;
    private int[] nums;
    private int size;

    public KthLargest(int k, int[] nums) 
    {
        this.k = k;
        this.nums = nums;
        this.size = nums.length;

        sort(nums);
        reduceLength(nums, k);
    }

    public int add(int val) 
    {
        if (size < k)
        {
            nums[size] = val;
            size++;
            sort(nums);
        }
        else if (nums[k - 1] < val)
        {
            nums[k - 1] = val;
            sort(nums);
        }

        return nums[k - 1];
    }

    public void sort(int[] nums)
    {
        for (int i = 0; i < size; i++)
        {
            for (int j = i + 1; j < size; j++)
            {
                if (nums[i] < nums[j])
                {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
    }

    public void reduceLength(int[] nums, int k)
    {
        int[] newNums = new int[k];

        size = Math.min(k, nums.length);

        for (int i = 0; i < size; i++)
        {
            newNums[i] = nums[i];
        }

        this.nums = newNums;
    }
}
