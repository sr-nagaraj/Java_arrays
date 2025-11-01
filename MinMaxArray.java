
class Main {
    public static void main(String[] args) {
        int[] arr ={3,5,4,7,8,9,10};
        int min = FindMin(arr);
        int max = FindMax(arr);

        System.out.println("The minimum element is " + min);
        System.out.println("The maximum element is " + max);

    }

    public static int FindMin(int[] arr){
        int minn = arr[0];
        for(int i = 0; i < arr.length;i++){
            if(arr[i]  <  minn )
            {
                minn = arr[i];
            }
        }
        return minn;
    }

    public static int FindMax(int[] arr){
        int max = arr[0];
        for(int i = 0; i < arr.length;i++){
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        return max;
    }
}
