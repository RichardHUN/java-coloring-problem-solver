package model;

import lombok.Getter;

import java.util.List;

@Getter
public abstract class Problem<T> {
    private final State<T> initialState;

    public Problem(State<T> initialState){
        this.initialState = initialState;
    }

    /**
     * Gives back the starting {@link Node} of the {@link Problem}
     * @return the starting {@link Node}
     */
    public abstract Node<T> getStartingNode();

    /**
     * Gives back all the available {@link Action Actions} from the given {@link State}.
     * @param state {@link Action Actions} available form this {@link State} will be returned
     * @return {@link Action Actions} available from the given {@link State}
     */
    public abstract List<Action<T>> actions(State<T> state);

    /**
     * Returns the result {@link State} after performing the given {@link Action} from the given {@link State}
     * @param state the given {@link State}
     * @param action the given {@link Action}
     * @return the result {@link State}
     */
    public abstract State<T> result(State<T> state, Action<T> action);

    /**
     * Checks if the given {@link State} is a goal state.
     * @param state the given {@link State}
     * @return {@code true}, if the given {@link State} is a goal state, {@code false} otherwise.
     */
    public abstract boolean goalTest(State<T> state);

    /**
     * Gives back the cost of performing the given {@link Action} from {@code state1}
     * @param state1 the {@link State} from which the move is calculated
     * @param action the performed {@link Action}
     * @return the cost
     */
    public abstract int pathCost(State<T> state1, Action<T> action);
    //public abstract int value(State<T> state);
}
