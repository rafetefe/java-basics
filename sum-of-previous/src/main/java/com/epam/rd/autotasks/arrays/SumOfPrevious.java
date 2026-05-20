package com.epam.rd.autotasks.arrays;

import java.util.Arrays;

public class SumOfPrevious {

    public static void main(String[] args) {
        int[] array = new int[]{1, -1, 0, 4, 6, 10, 15, 25};

        System.out.println(Arrays.toString(getSumCheckArray(array)));
    }

    public static boolean[] getSumCheckArray(int[] array){

        boolean[] results = new boolean[array.length];
        for(int i = 0; i< array.length;i++){
            if(i == 0 || i == 1){
                results[i] = false;
            }else{
                results[i] = (array[i-2] + array[i-1] == array[i]);
            }
        }
        return results;
        //throw new UnsupportedOperationException();
    }
}
