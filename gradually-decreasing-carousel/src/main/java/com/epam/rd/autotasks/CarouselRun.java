package com.epam.rd.autotasks;

public class CarouselRun {

    DecrementingCarousel carousel;

    public CarouselRun(DecrementingCarousel decrementingCarousel){
        this.carousel = decrementingCarousel;
    }

    public int next() {
        return carousel.next();
    }

    public boolean isFinished() {
        return carousel.getSum() == 0;
    }

}
