package com.epam.rd.autotasks;

import java.util.Locale;
import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        QE(a,b,c);
    }

    private static void QE(double a, double b, double c){
        double inSqrt = (b*b) - 4*a*c;
        if(inSqrt<0){
            System.out.println("no roots");
        }else if(inSqrt == 0){
            System.out.println(-b / (2*a));
        }
        else {
            double t = Math.sqrt(inSqrt);
            double root1 = (-b + t) / (2 * a);
            double root2 = (-b - t) / (2 * a);
            System.out.println(root1 + " " + root2);
        }
    }
}