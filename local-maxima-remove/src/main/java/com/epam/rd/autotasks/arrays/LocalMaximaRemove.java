package com.epam.rd.autotasks.arrays;

import java.util.Arrays;

public class LocalMaximaRemove {

    public static void main(String[] args) {
        int[] array = new int[]{-18, 21, 3, 6, 7, 65};
        int[] result = removeLocalMaxima(array);
        System.out.println(Arrays.toString(result));
    }

    public static int[] removeLocalMaxima(int[] array){
        int[] resultList = new int[array.length];
        int readIndex = 0;
        int writeIndex = 0;

        if(array.length <= 2){
            return new int[] {Math.min(array[0], array[1])};
        }

        if(isRightBigger(readIndex, array)){
            resultList[writeIndex] = array[readIndex];
            writeIndex++;
        }


        while(readIndex < array.length-1){
            if(array[readIndex] <= array[readIndex-1] || array[readIndex] <= array[readIndex+1]){
                resultList[writeIndex] = array[readIndex];
                writeIndex++;
            }
            readIndex++;
        }

        if(array[readIndex] <= array[readIndex -1]){
            resultList[writeIndex] = array[readIndex];
        }else{
            writeIndex--;
        }

        return Arrays.copyOf(resultList, writeIndex+1);

        //throw new UnsupportedOperationException();
    }

    private static boolean isRightSmaller(int index, int[] arr){
        return arr[index+1] < arr[index];
    }

    private static boolean isLeftSmaller(int index, int[] arr){
        return arr[index-1] > arr[index];
    }
}
