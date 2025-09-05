import  java.io.*;
import java.util.*;

 class FirstElementSimple {
    public static int firstElement(int[] arr, int n, int k) {
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count == k) {
                return arr[i];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 4, 5, 2, 6, 1, 4};
        int k = 2;
        int result = firstElement(arr, arr.length, k);
        System.out.println(result); 
    }
}
