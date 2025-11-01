
class Main {
    public static void main(String[] args) {
        int[] arr ={3,5,4,7,8,9,10};
        int sum = FindSum(arr);
        double average = FindAverage(arr);

        System.out.println("The sum of  Array is " + sum);
        System.out.println("The Average of Array is " + average);
    }

    public static int FindSum(int[] arr){
        int sum = 0;
        for (int i = 0;i < arr.length;i++)
        {
            sum = sum+arr[i];
        }
        return sum;
    }

    public static double FindAverage(int[] arr){
        int sum = FindSum(arr);
        return (double) sum / arr.length;
    }
}