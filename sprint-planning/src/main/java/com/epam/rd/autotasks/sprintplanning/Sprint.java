package com.epam.rd.autotasks.sprintplanning;

import com.epam.rd.autotasks.sprintplanning.tickets.Bug;
import com.epam.rd.autotasks.sprintplanning.tickets.Ticket;
import com.epam.rd.autotasks.sprintplanning.tickets.UserStory;

public class Sprint {

    private final int limit;
    private final int capacity;
    private int currentTicketCount;
    private int currentCapacity;
    private final SmartArray tickets;

    public Sprint(int capacity, int ticketsLimit) {
        BbsClass bb = new BbsClass();
        this.capacity=capacity;
        this.limit=ticketsLimit;
        currentCapacity=0;
        currentTicketCount=0;
        tickets = new SmartArray(ticketsLimit);
    }

    private boolean valideteConditions(Ticket ticket){
        boolean flag = ticket != null;
        flag = flag && capacity - currentCapacity - ticket.getEstimate() >= 0;
        flag = flag && limit - currentTicketCount > 0;
        flag = flag && !ticket.isCompleted();
        return flag;
    }

    public boolean addUserStory(UserStory userStory) {
        if(valideteConditions(userStory)){

            for(Ticket dependency : userStory.getDependencies()){
                boolean found = false;

                for(Ticket ticket : tickets.getList()){
                    if(dependency.equals(ticket)){
                        found = true;
                        break;
                    }
                }

                if(!found){
                    return false;
                }
            }

            currentTicketCount++;
            currentCapacity+= userStory.getEstimate();
            return tickets.add(userStory);
        }
        return false;
    }

    public boolean addBug(Bug bugReport) {
        if(valideteConditions(bugReport)){
            currentTicketCount++;
            currentCapacity+= bugReport.getEstimate();
            return tickets.add(bugReport);
        }
        return false;
    }

    public Ticket[] getTickets() {
            return tickets.getList();
    }

    public int getTotalEstimate() {
            return currentCapacity;
    }
}
