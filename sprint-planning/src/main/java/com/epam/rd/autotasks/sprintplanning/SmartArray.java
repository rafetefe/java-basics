package com.epam.rd.autotasks.sprintplanning;

import com.epam.rd.autotasks.sprintplanning.tickets.Ticket;

import java.util.Arrays;

public class SmartArray {

    private final Ticket[] list;
    private int index;

    public SmartArray(int capacity){
        list = new Ticket[capacity];
        index = 0;
    }

    public boolean add(Ticket ticket){
        if(index==list.length){
            return false;
        }
        list[index] = ticket;
        index++;
        return true;
    }

    public Ticket[] getList() {
        return Arrays.copyOf(list, index);
    }

    public int size(){

        AbsClass ad = new BbsClass();
        return index;

    }
}
