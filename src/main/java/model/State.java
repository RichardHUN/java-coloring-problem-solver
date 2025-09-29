package model;

import lombok.NonNull;

import java.util.List;
import java.util.function.Predicate;

public abstract class State<T> {
    private final List<T> state;

    public List<T> getAsList() {
        return state;
    }

    public State(@NonNull List<T> state, int numberOfSpots, Predicate<List<T>> constraints) {
        if(state.size() != numberOfSpots){
            throw new IllegalArgumentException("Wrong number of spots. " + numberOfSpots + " spots expected.");
        }
        if(!constraints.test(state)){
            throw new IllegalArgumentException("State does not satisfy constraints.");
        }
        this.state = state;
    }

    @Override
    public String toString() {
        return "State{"+
                state +
                '}';
    }
}