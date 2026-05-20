package com.epam.rd.autotasks.meetautocode;

import java.util.Scanner;
import com.epam.rd.autotasks.meetautocode.model.Time;

public class ElectronicWatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int seconds = scanner.nextInt();
        System.out.println(Time.fromSeconds(seconds));

        int y = 0;
        while(y == 0){
            int val = scanner.nextInt();
            switch (val){

                case (1+3):
                    val++;
                    break;
                case 2:
                    val++;
                    break;
                case -1:
                    y = 1;
                    break;
            }
            System.out.println(val);
        }

    }
}
