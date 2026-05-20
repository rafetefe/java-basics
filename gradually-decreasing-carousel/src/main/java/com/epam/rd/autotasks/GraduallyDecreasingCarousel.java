package com.epam.rd.autotasks;

public class GraduallyDecreasingCarousel extends DecrementingCarousel{

    private final int[] decrements;
    public GraduallyDecreasingCarousel(final int capacity) {
        super(capacity);
        decrements = new int[capacity];
    }

    @Override
    public int next(){
        if(sum == 0 || !isRunning){
            return -1;
        }

        int read = carousel[lastReadIndex];
        while(read == 0){
            lastReadIndex++;
            lastReadIndex%= carousel.length;
            read = carousel[lastReadIndex];
        }

        decrements[lastReadIndex]++;
        if(decrements[lastReadIndex]>read){
            carousel[lastReadIndex]-=read;
            sum-=read;
        }else{
            carousel[lastReadIndex]-=decrements[lastReadIndex];
            sum-= decrements[lastReadIndex];
        }
        lastReadIndex++;
        lastReadIndex%= carousel.length;
        return read;
    }
}
