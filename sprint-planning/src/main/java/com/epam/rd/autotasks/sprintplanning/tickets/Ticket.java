package com.epam.rd.autotasks.sprintplanning.tickets;

import java.util.Objects;

public class Ticket {

    private boolean completed;
    private final String name;
    private final int estimate;
    private final int id;

    public Ticket(int id, String name, int estimate) {
        this.id=id;
        this.estimate=estimate;
        this.name=name;
        this.completed=false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        completed=true;
    }

    public int getEstimate() {
        return estimate;
    }

    protected void setCompleted(boolean status){
        completed = status;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Ticket ticket = (Ticket) object;
        return completed == ticket.completed && estimate == ticket.estimate && id == ticket.id && Objects.equals(name, ticket.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(completed, name, estimate, id);
    }
}
