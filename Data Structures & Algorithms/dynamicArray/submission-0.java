class DynamicArray 
{
    private int[] arr;
    private int size;

    public DynamicArray(int capacity) 
    {
        if (capacity <= 0)
        {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }

        arr = new int[capacity];
        size = 0;
    }

    public int get(int i) 
    {
        if (i >= size || i < 0)
        {
            throw new IndexOutOfBoundsException("Invalid Index: " + i);
        }

        return arr[i];
    }

    public void set(int i, int n) 
    {
        if (i >= size || i < 0)
        {
            throw new IndexOutOfBoundsException("Invalid Index: " + i);
        }

        arr[i] = n;
    }

    public void pushback(int n) 
    {
        if (size == arr.length) resize();

        arr[size] = n;
        size++;    
    }

    public int popback() 
    {
        if (size == 0)
        {
            throw new IllegalStateException("Array is empty.");
        }

        int temp = arr[size - 1];
        size--;

        return temp;
    }

    private void resize() 
    {
        int capacity = arr.length * 2;
        int[] newArr = new int[capacity];

        for(int i = 0; i < size; i++)
        {
            newArr[i] = arr[i];
        }

        arr = newArr;
    }

    public int getSize() 
    {
        return size;
    }

    public int getCapacity() 
    {
        return arr.length;
    }
}
