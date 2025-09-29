package coloring;

import lombok.Getter;
import model.Action;
import model.Node;
import model.Problem;
import model.State;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class ColoringProblem extends Problem<Colors> {
    @Getter
    private static final Predicate<List<Colors>> isGoal =
            colors -> (
                    colors.stream().noneMatch(Objects::isNull)
                            &&
                    colors.get(0) != colors.get(1)
                            &&
                    colors.get(1) != colors.get(2)
                            &&
                    colors.get(2) != colors.get(3)
                            &&
                    colors.get(1) != colors.get(3)
            );

    public ColoringProblem() {
        super(new ColoringState(
                new ArrayList<>(
                        Collections.nCopies(ColoringState.getNumberOfColorables(), null)
                )
            )
        );
    }

    /**
     * Gives back the starting {@link Node} of the {@link Problem}
     *
     * @return the starting {@link Node}
     */
    @Override
    public Node<Colors> getStartingNode() {
        return new ColoringNode(this.getInitialState(), null, null);
    }

    /**
     * Gives back all the available {@link Action Actions} from the given {@link State}.
     *
     * @param state {@link Action Actions} available form this {@link State} will be returned
     * @return {@link Action Actions} available from the given {@link State}
     */
    @Override
    public List<Action<Colors>> actions(State<Colors> state) {
        return ColoringAction.getActions();
    }

    /**
     * Returns the result {@link State} after performing the given {@link Action} from the given {@link State}
     *
     * @param state  the given {@link State}
     * @param action the given {@link Action}
     * @return the result {@link State}
     */
    @Override
    public State<Colors> result(State<Colors> state, Action<Colors> action) {
        ArrayList<Colors> newState = new ArrayList<>(state.getAsList());
        for (int i = 0; i < newState.size(); i++) {
            if (newState.get(i) == null) {
                newState.set(i, action.getAction());
                return new ColoringState(newState);
            }
        }
        throw new IllegalStateException("Cannot color anymore. Map is already fully colored.");
    }

    /**
     * Checks if the given {@link State} is a goal state.
     *
     * @param state the given {@link State}
     * @return {@code true}, if the given {@link State} is a goal state, {@code false} otherwise.
     */
    @Override
    public boolean goalTest(State<Colors> state) {
        return isGoal.test(state.getAsList());
    }

    /**
     * Gives back the cost of performing the given {@link Action} from {@code state1}
     *
     * @param state1 the {@link State} from which the move is calculated
     * @param action the performed {@link Action}
     * @return the cost
     */
    @Override
    public int pathCost(State<Colors> state1, Action<Colors> action) {
        return action == null ? 0 : 1;
    }
}
