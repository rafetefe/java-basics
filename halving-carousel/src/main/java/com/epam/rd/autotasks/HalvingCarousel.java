package com.epam.rd.autotasks;

public class HalvingCarousel extends DecrementingCarousel {

    public HalvingCarousel(final int capacity) {
        super(capacity);
    }

    @Override
    public int next(){
        if(sum == 0 || !isRunning){
            return -1;
        }

        int read = carousel[lastReadIndex];
        while(read == 0){
            lastReadIndex = (lastReadIndex + 1) % carousel.length;
            read = carousel[lastReadIndex];
        }

        carousel[lastReadIndex] = read / 2;
        sum-=(read - (read/2));
        lastReadIndex = (lastReadIndex + 1) % carousel.length;
        return read;
    }

}
