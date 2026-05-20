package com.epam.rd.autotasks.meetautocode.model;

public class Time {

    int second;
    int minute;
    int hour;

    private Time(int second, int minute, int hour){
        this.second = second;
        this.minute = minute;
        this.hour = hour;
    }

    public static Time fromSeconds(int seconds){
        int second = seconds % 60;
        int minute = (seconds / 60) % 60;
        int hour = ((seconds / 60) / 60) % 24;
        return new Time(second, minute, hour);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append(hour).append(":");
        if(minute<10){
            sb.append("0");
        }
        sb.append(minute).append(":");
        if(second<10) {
            sb.append("0");
        }
        sb.append(second);

        return sb.toString();
    }
}
