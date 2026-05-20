package com.epam.rd.autotasks;

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Use Scanner methods to read input
        int input = scanner.nextInt();
        int sum = 0;
        int count = 0;
        while(input != 0){
            sum+=input;
            count++;
            input = scanner.nextInt();
        }
        System.out.println(sum/count);

    }

}