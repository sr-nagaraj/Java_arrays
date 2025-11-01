
class Main {
    public static void main(String[] args)
    {
        int[] arr ={3,5,4,7,8,9,10};
        int target = 9;
        int result = LinearSearch(arr , target);
        System.out.println("The element found at index " + result);
    }

    public static int LinearSearch(int[] arr, int target)
    {
        for (int i = 0; i < arr.length;i++)
        {
            if(arr[i] == target)
            {
                return i;
            }
        }
        return -1;
    }
}