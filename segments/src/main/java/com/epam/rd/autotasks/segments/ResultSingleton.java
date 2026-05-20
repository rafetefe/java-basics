package com.epam.rd.autotasks.segments;

public class ResultSingleton {

    public double[][] results = new double[12][2];
    public int indx = 0;
    static ResultSingleton singleton;

    private ResultSingleton(){
    }

    static ResultSingleton getResultSingleton(){
        if(singleton == null){
            singleton = new ResultSingleton();
        }
        return singleton;
    }
}
