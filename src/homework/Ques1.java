package homework;

import java.util.Scanner;

public class Ques1 {
    static void traverse(int arr[][]){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j< arr.length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows in matrix");
        int r = sc.nextInt();

        System.out.print("Enter the number of columns in matrix");
        int c = sc.nextInt();


        int nums[] = new int[r*c];
        int arr[][] = new int[r][c];
        int k=0;

        System.out.println("Enter the elements in matrix row wise");
        for(int i=0; i<r*c; i++){
            nums[i] = sc.nextInt();
        }

        int row_start = 0;
        int col_start = 0;
        int row_end = r-1;
        int col_end = c-1;

        while(row_start<=row_end && col_start<=col_end){
            for(int j=col_start; j<col_end+1; j++){
                arr[row_start][j]=nums[k++];
            }
            row_start++;
            if (row_start>row_end){
                break;
            }

            for(int i=row_start;i<row_end+1;i++){
                arr[i][col_end]=nums[k++];
            }
            col_end--;
            if(col_start>col_end){
                break;
            }

            for(int j=col_end; j>col_start-1; j--){
                arr[row_end][j]=nums[k++];
            }
            row_end--;
            if(row_start>row_end){
                break;
            }

            for(int i=row_end; i>row_start-1; i--){
                arr[i][col_start]=nums[k++];
            }
            col_start++;
            if(col_start>col_end){
                break;
            }
        }

        System.out.println();
        Ques1.traverse(arr);
    }
}
//import java.util.Scanner;

//public class Ques3 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the number of stairs ");
//        int num = sc.nextInt();
//
//        int result = (int) Math.pow(2,num-1);
//        System.out.println("The number of ways to climb stairs is " + result);
//    }
//}