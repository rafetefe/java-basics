package com.epam.rd.autotasks;

public class DecrementingCarousel {

    int[] carousel;
    int lastReadIndex;
    int sum;
    boolean isRunning;

    public DecrementingCarousel(int capacity) {
        carousel = new int[capacity];
        lastReadIndex = 0;
        sum = 0;
        isRunning = false;
    }

    public boolean addElement(int element){
        if(element <= 0 || lastReadIndex == carousel.length || isRunning){
            return false;
        }
        carousel[lastReadIndex] = element;
        lastReadIndex = lastReadIndex + 1;
        sum+=element;
        return true;
    }

    public CarouselRun run(){
        if(isRunning){
            return null;
        }
        isRunning=true;
        return new CarouselRun(this);
    }
}
