package com.epam.rd.autotasks.intersection;

public class Line {

    int k;
    int b;

    public Line(int k, int b) {
        this.k = k;
        this.b = b;
    }

    public Point intersection(Line other) {
        if(other.k - this .k == 0){
            return null;
        }

        int x = (this.b - other.b) / (other.k - this.k);
        int y = x * this.k + this.b;

        return new Point(x,y);

        //throw new UnsupportedOperationException();
    }

}
