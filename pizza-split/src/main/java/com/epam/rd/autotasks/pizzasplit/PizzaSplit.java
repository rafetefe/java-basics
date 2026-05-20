package com.epam.rd.autotasks.pizzasplit;

import java.util.Scanner;

public class PizzaSplit {
    public static void main(String[] args) {
        //Write a program, reading number of people and number of pieces per pizza and then
        //printing minimum number of pizzas to order to split all the pizzas equally and with no remainder
        Scanner scanner = new Scanner(System.in);
        int countPeople = scanner.nextInt();
        int slices = scanner.nextInt();
        int gcd = gcd(countPeople,slices);
        int lcm = countPeople * slices / gcd;
        System.out.println(lcm/slices);
    }

    private static int gcd(int a, int b){
        if(a == 0){
            return b;
        }
        if(b == 0){
            return a;
        }

        int k;

        for(k = 0; ((a | b) & 1) == 0; ++k){
            a >>= 1;
            b >>= 1;
        }

        while ((a & 1) == 0) {
            a >>= 1;
        }

        do{
            while((b & 1) == 0){
                b >>=1;
            }

            if(a>b){
                int temp = a;
                a = b;
                b=temp;
            }
            b=(b-a);
        }while(b!=0);

        return a << k;
    }
}