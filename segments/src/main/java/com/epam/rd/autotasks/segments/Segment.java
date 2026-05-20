package com.epam.rd.autotasks.segments;

import static java.lang.Math.abs;

class Segment {

    private Point start;
    private Point end;

    public Segment(Point start, Point end) {
        if(start == null || end == null){
            throw new RuntimeException();
        }
        if(start.equals(end)){
            throw new IllegalArgumentException();
            //degenerate handling
        }
        this.start = start;
        this.end = end;
    }

    double length() {
        return Math.sqrt(
                Math.pow(start.getX() - end.getX(), 2) +
                Math.pow(start.getY() - end.getY(), 2)
        );
    }

    Point middle() {
        return new Point((start.getX() + end.getX()) / 2, (start.getY() + end.getY()) / 2);
    }

    Point getStart(){
        return start;
    }

    Point getEnd(){
        return end;
    }

    private boolean doBoundingBoxCollide(){
        boolean result = false;
        if(start.getX())

            //2, -5
            //
    }

    private boolean isSlopeEqual(Segment another){
        return new SlopeAdaptor(this).equals(new SlopeAdaptor(another));
    }

    Point intersection(Segment another) {

        double t1 = (X1_X3(another) *Y3_Y4(another)) - (Y1_Y3(another)  *X3_X4(another));
        double t2 = (X1_X2()        *Y3_Y4(another)) - (Y1_Y2()         *X3_X4(another));
        double t = t1/t2;
        double u1 = (X1_X2()        *Y1_Y3(another)) - (Y1_Y2()         *X1_X3(another));
        double u2 = (X1_X2()        *Y3_Y4(another)) - (Y1_Y2()         *X3_X4(another));
        double u = u1/u2;

        if(another.getEnd().getX() < start.getX() || another.getStart().getX() > end.getX() || another.getEnd().getY() < start.getY() || another.getStart().getY() > end.getY()){
            return null;
        }

        if(u2 == 0 || t2 == 0){
            return null;
        }

        boolean condT = t >= 0 && t <= 1;
        boolean condU = u >= 0 && u <= 1;

        if (condT != condU || t+u == 0) {

            if (!isSlopeEqual(another)) {
                if (start.equals(another.start) || start.equals(another.end)) {
                    return start;
                }
                if (end.equals(another.start) || end.equals(another.end)) {
                    return end;
                }
            } else {
                return null;
            }

            if (condT) {
                double x = start.getX() + (t * X2_X1());
                double y = start.getY() + (t * Y2_Y1());
                return new Point(x, y);
            } else if (condU) {
                double x = another.getStart().getX() + (u * X4_X3(another));
                double y = another.getStart().getY() + (u * Y4_Y3(another));
                return new Point(x, y);
            }
        }

        return null;
    }

    public double Y2_Y1(){
        return end.getY() - start.getY();
    }
    public double X2_X1(){
        return end.getX() - start.getX();
    }
    public double X4_X3(Segment another){
        return another.X2_X1();
    }
    public double Y4_Y3(Segment another){
        return another.Y2_Y1();
    }
    public double X1_X2(){
        return start.getX() - end.getX();
    }
    public double Y1_Y2() {return start.getY() - end.getY(); }
    public double X3_X4(Segment another){
        return another.X1_X2();
    }
    public double Y3_Y4(Segment another){
        return another.Y1_Y2();
    }
    public double X1_X3(Segment another){
        return start.getX() - another.getStart().getX();
    }
    public double Y1_Y3(Segment another){
        return start.getY() - another.getStart().getY();
    }
}
