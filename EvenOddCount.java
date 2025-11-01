// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
        int[] arr = {1,23,45,6,78,3,44,56};
        int evencount = EvenCount(arr);
        System.out.println(evencount);
        int oddcount = oddCount(arr);
        System.out.println( oddcount);

    }
    public static int EvenCount(int[] arr){
        int  evencount = 0;
        for (int i=0;i<arr.length;i++){
            if(arr[i] %2 == 0){
                evencount ++;
            }
        }
        return evencount;
    }
    public static int oddCount(int[] arr){
        int  oddcount = 0;
        for (int i=0;i<arr.length;i++){
            if(arr[i] %2 == 0){
                oddcount ++;
            }
        }
        return oddcount;
    }
}