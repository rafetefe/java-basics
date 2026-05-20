package com.epam.rd.autotasks.snail;

import java.util.Scanner;

public class Snail
{
    public static void main(String[] args)
    {
        //Write a program that reads a,b and h (line by lyne in this order) and prints
        //the number of days for which the snail reach the top of the tree.
        //a - feet that snail travels up each day, b - feet that slides down each night, h - height of the tree
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int h = scanner.nextInt();

        //2, 1
        //1, 1 or greater
        if(b >= a && a < h){
            System.out.println("Impossible");
        }else if(a >= h){
            System.out.println(1);
        }else{
            int day = 0;
            int sum = 0;
            while(sum < h){
                day++;
                sum+=a;
                if(sum >=h){
                    System.out.println(day);
                    break;
                }
                sum-=b;
            }
        }
    }
}
