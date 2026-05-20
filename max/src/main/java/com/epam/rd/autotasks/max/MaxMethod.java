package com.epam.rd.autotasks.max;

public class MaxMethod {
    public static int max(int[] values) {
        int max = Integer.MIN_VALUE;
        for(int x : values){
            if (max < x){
                max = x;
            }
        }
        return max;
        //throw new UnsupportedOperationException();
    }
}
