package com.epam.rd.autotasks;

public class CarouselRun {

    int[] carousel;
    int lastReadIndex;
    int sum;

    public CarouselRun(DecrementingCarousel decrementingCarousel){
        carousel = decrementingCarousel.carousel;
        sum = decrementingCarousel.sum;
        lastReadIndex = decrementingCarousel.lastReadIndex = 0;
    }

    public int next() {
        if(sum == 0){
            return -1;
        }

        int read = carousel[lastReadIndex];
        while(read == 0){
            lastReadIndex = (lastReadIndex + 1) % carousel.length;
            read = carousel[lastReadIndex];
        }

        carousel[lastReadIndex] = read - 1;
        sum--;
        lastReadIndex = (lastReadIndex + 1) % carousel.length;
        return read;
    }

    public boolean isFinished() {
        return sum == 0;
    }

}
