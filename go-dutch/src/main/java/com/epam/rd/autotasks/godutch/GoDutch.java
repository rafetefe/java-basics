package com.epam.rd.autotasks.godutch;

import java.util.Scanner;

public class GoDutch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int amount = scanner.nextInt();
        int friendCount = scanner.nextInt();
        if(amount < 0){
            System.out.println("Bill total amount cannot be negative");
        } else if (friendCount <= 0) {
            System.out.println("Number of friends cannot be negative or zero");
        }else{
            amount = amount * 110 / 100;
            System.out.println(amount / friendCount);
        }
    }