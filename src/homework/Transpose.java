package homework;

import java.util.Scanner;

public class Transpose {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr1 = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }


        if (arr1.length == 3 && arr1[0].length == 3) {
            display(arr1);
            int[][] arr2 = new int[3][3];
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    arr2[j][i] = arr1[i][j];
                }
            }
            display(arr2);
        } else {
            System.out.println("Matrix is not 3x3.");
        }
    }
    public static void display(int[][] mat) {
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}