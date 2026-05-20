package com.epam.rd.autotasks.sprintplanning.tickets;

import java.util.Arrays;
import java.util.Objects;

public class UserStory extends Ticket {

    private final UserStory[] dependencies;

    public UserStory(int id, String name, int estimate, UserStory... dependsOn) {
        super(id, name, estimate);
        dependencies = dependsOn;
    }

    @Override
    public void complete() {
        boolean flag = true;
        for(UserStory us : dependencies){
            flag = flag && us.isCompleted();
        }
        this.setCompleted(flag);
    }

    public UserStory[] getDependencies() {
        return dependencies.clone();
    }

    @Override
    public String toString() {
        return String.format("[US %d] %s", getId(), getName());
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        UserStory userStory = (UserStory) object;
        return Objects.deepEquals(dependencies, userStory.dependencies);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), Arrays.hashCode(dependencies));
    }
}
