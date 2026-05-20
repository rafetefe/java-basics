package com.epam.rd.autotasks;

public class DecrementingCarouselWithLimitedRun extends DecrementingCarousel{

    private int limit;
    public DecrementingCarouselWithLimitedRun(final int capacity, final int actionLimit) {
        super(capacity);
        limit = actionLimit;
    }

    @Override
    public int next(){
        if(sum == 0 || !isRunning || limit == 0){
            return -1;
        }

        int read = carousel[lastReadIndex];
        while(read == 0){
            lastReadIndex++;
            lastReadIndex%=carousel.length;
            read = carousel[lastReadIndex];
        }

        limit--;
        carousel[lastReadIndex]--;
        sum--;
        lastReadIndex++;
        lastReadIndex%=carousel.length;
        return read;
    }

    @Override
    public boolean isFinished(){
        return sum == 0 || limit == 0;
    }
}
