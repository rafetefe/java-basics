package com.epam.rd.autotasks;

public class DecrementingCarousel {

    protected int[] carousel;
    protected int lastReadIndex;
    protected int sum;
    protected boolean isRunning;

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
        lastReadIndex = 0;
        return new CarouselRun(this);
    }

    public int next(){
        if(sum == 0 || !isRunning){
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

    public int getSum(){
        return sum;
    }
}
