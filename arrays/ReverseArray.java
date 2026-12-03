package arrays;

public class ReverseArray {
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void reverseArray(int[] numbers, int start, int end){
        while(start<end){
            int temp =numbers[start];
            numbers[start]=numbers[end];
            numbers[end]= temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        printArray(arr);
        reverseArray(arr,0,arr.length-1);
        printArray(arr);
    }
}
