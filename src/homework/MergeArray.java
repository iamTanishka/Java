package homework;

import java.util.Scanner;

public class MergeArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //-------------------------------array1----------------------------------------
        System.out.println("Enter the size of array");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("Enter the values of first array");
        for(int i=0 ; i<size1 ; i++){
            System.out.println("Enter value" + (i+1));
            arr1[i] = sc.nextInt();
        }
        System.out.println("array 1 created");
        /*System.out.println("Array1:");
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i] + " ");
        }*/

        //------------------------------array2---------------------------------------
        System.out.println("Enter the size of array");
        int size2 = sc.nextInt();
        int[] arr2 = new int[size2];

        System.out.println("Enter the values of first array");
        for(int i=0 ; i<size2 ; i++){
            System.out.println("Enter value" + (i+1));
            arr2[i] = sc.nextInt();
        }
        System.out.println("array 2 created");
        /*System.out.println("array2");
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i] + " ");
        }
         */

        //-------------------------------merged------------------------------------
        int[] merged = new int[size1+size2];
        for (int i=0 ; i<size1 ;i++){
            merged[i] = arr1[i];
        }
        for (int i=0 ; i<size2 ; i++){
            merged[i+size2] = arr2[i];
        }

        System.out.println("Merged Array:");
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i] + " ");
        }
    }
}
