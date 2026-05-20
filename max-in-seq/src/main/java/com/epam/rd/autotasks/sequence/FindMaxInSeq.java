package com.epam.rd.autotasks.sequence;
import java.util.Scanner;

public class FindMaxInSeq {
    public static int max() {

        Scanner scanner = new Scanner(System.in);
        int max = Integer.MIN_VALUE;
        int input = scanner.nextInt();
        while(input != 0){
            if(max<input){
                max = input;
            }
            input = scanner.nextInt();
        }
        return max;
    }

    public static void main(String[] args) {

        System.out.println("Test your code here!\n");

        // Get a result of your code

        System.out.println(max());
    }
}
