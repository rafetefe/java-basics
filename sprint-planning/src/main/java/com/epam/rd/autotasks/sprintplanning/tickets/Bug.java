package com.epam.rd.autotasks.sprintplanning.tickets;

import java.util.Objects;

public class Bug extends Ticket {

    private final UserStory userStory;

    public static Bug createBug(int id, String name, int estimate, UserStory userStory) {
        if(userStory == null || !userStory.isCompleted()){
            return null;
        }
        return new Bug(id, name, estimate, userStory);
    }

    private Bug(int id, String name, int estimate, UserStory userStory) {
        super(id, name, estimate);
        this.userStory = userStory;
    }

    @Override
    public String toString() {
        return String.format("[Bug %d] %s: %s", getId(), userStory.getName(), getName());
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Bug bug = (Bug) object;
        return Objects.equals(userStory, bug.userStory);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), userStory);
    }
}
