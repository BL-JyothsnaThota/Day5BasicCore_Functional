package Functional;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;

public class TwoDArray {

    // Method to read and print Integer 2D Array
    public static void int2DArray() {
        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out), true);

        System.out.print("Enter number of rows: ");
        int m = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int n = sc.nextInt();

        int[][] arr = new int[m][n];

        System.out.println("Enter elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        out.println("2D Integer Array:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                out.print(arr[i][j] + " ");
            }
            out.println();
        }
    }

    public static void main(String[] args) {
        int2DArray();
    }
}
