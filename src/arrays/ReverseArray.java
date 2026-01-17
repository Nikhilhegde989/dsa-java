package arrays;

import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
//        int[] reversedArray = reverse(arr);
        reverseInPlace(arr);
        // Arrays are passed by value, but the value is a reference, (Kind of pass by reference)
        // so in-place modifications affect the original array


        System.out.println("\n array after reversing = " + Arrays.toString(arr));
//        for(int i =0; i<reversedArrary.length;i++){
//            System.out.println(reversedArray[i]);
//        }

    }

    public static int[] reverse(int[] array){
        int[] reversedArray = new int[array.length];
        for(int i = array.length-1; i >=0; i--){
            reversedArray[array.length-1-i] = array[i];
        }
        return reversedArray;
    }

    public  static void reverseInPlace(int[] array){
        for(int i =0; i<(array.length/2);i++) {
            int tempArrayValue = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = tempArrayValue;
        }
    }

    //time complexity = O(n) O(n/2)= O(n)
    //space complexity = O(1) because we are using only 1 temp var creation.
    //Even if you put tempArrayValue outside of the loop, the space complexity will still remain same because in Java
    //local variables are created per stack (function) and they are destroyed when the function returns until it uses the same variable
}
