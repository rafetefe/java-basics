package com.epam.rd.autotasks.matrices;
import java.util.Arrays;

public class MultiplyMatrix {
    public static int[][] multiply(int[][] matrix1, int[][] matrix2)  {

        int[][] result = new int[matrix1.length][matrix2[0].length];

        if(matrix1[0].length != matrix2.length){
            throw new RuntimeException("Undefined" + matrix1.length +"x"+matrix1[0].length + " " + matrix2.length + "x" + matrix2[0].length);
        }

        for (int t = 0; t < matrix2[0].length; t++) {

            for (int i = 0; i < matrix1.length; i++) {
                int sum = 0;
                for (int j = 0; j < matrix1[0].length; j++) {
                    sum += matrix1[i][j] * matrix2[j][i];
                }
                result[i][t] = sum;
            }

        }



        return result;
    }

    static void calculateCell(int[][] matrix1, int[][] matrix2, int outputCol, int outputRow){
        int sum = 0;
        for (int i = outputCol; i < matrix1[0].length; i++) {
            for (int j = outputRow; j < matrix2.length ; j++) {
                sum+= matrix1[i][j] * matrix2[j][i];

                00 01, 00 01
                10 11, 10 11

                (0,0) -> a[0,0]*b[0,0] + a[0,1] * b[1,0];
                (0,1) -> a[]

            }
        }
    }

    public static void main(String[] args) {

        System.out.println("Test your code here!\n");

        // Get a result of your code

        int[][] a = {
                {0, 12345},
                {4509, 0},
                {3, 567} };

        int[][] b = {
                {653, 0, 25353},
                {0, 61, 6} };

        int[][] result = multiply(a, b);
        System.out.println(Arrays.deepToString(result).replace("],", "]\n"));
    }
}
