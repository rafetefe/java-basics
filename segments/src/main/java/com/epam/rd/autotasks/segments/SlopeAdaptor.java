package com.epam.rd.autotasks.segments;

import java.util.Objects;

public class SlopeAdaptor {

    double slope;

    public SlopeAdaptor(Segment s){
        slope = getSlope(s);
    }

    private double getSlope(Segment s){
        return s.Y2_Y1() / s.X2_X1();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SlopeAdaptor that = (SlopeAdaptor) o;
        return Double.compare(slope, that.slope) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(slope);
    }
}
