package coloring;

import model.Action;
import model.Node;
import model.State;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class ColoringProblemTest {

    @Test
    void getStartingNodeReturnsCorrectNode() {
        ColoringProblem problem = new ColoringProblem();
        Node<Colors> startingNode = problem.getStartingNode();
        assertNotNull(startingNode);
        assertNotNull(startingNode.getState());
        assertTrue(startingNode.getState().getAsList().stream().allMatch(Objects::isNull));
    }

    @Test
    void actionsReturnsNonEmptyList() {
        ColoringProblem problem = new ColoringProblem();
        State<Colors> state = problem.getStartingNode().getState();
        List<Action<Colors>> actions = problem.actions(state);
        assertNotNull(actions);
        assertFalse(actions.isEmpty());
    }

    @Test
    void resultAppliesActionCorrectly() {
        ColoringProblem problem = new ColoringProblem();
        State<Colors> initialState = problem.getStartingNode().getState();
        Action<Colors> action = ColoringAction.of(Colors.RED);
        State<Colors> resultState = problem.result(initialState, action);
        assertNotNull(resultState);
        assertEquals(Colors.RED, resultState.getAsList().get(0));
    }

    @Test
    void resultThrowsExceptionWhenStateIsFullyColored() {
        ColoringProblem problem = new ColoringProblem();
        ArrayList<Colors> fullyColored = new ArrayList<>();
        fullyColored.add(Colors.RED);
        fullyColored.add(Colors.BLUE);
        fullyColored.add(Colors.GREEN);
        fullyColored.add(Colors.YELLOW);
        fullyColored.add(Colors.PURPLE);
        State<Colors> state = new ColoringState(fullyColored);
        Action<Colors> action = ColoringAction.of(Colors.RED);
        assertThrows(IllegalStateException.class, () -> problem.result(state, action));
    }

    @Test
    void goalTestReturnsTrueForGoalState() {
        ColoringProblem problem = new ColoringProblem();
        Node<Colors> initialNode = problem.getStartingNode();
        initialNode = initialNode.getChildNode(ColoringAction.of(Colors.RED));
        initialNode = initialNode.getChildNode(ColoringAction.of(Colors.BLUE));
        initialNode = initialNode.getChildNode(ColoringAction.of(Colors.GREEN));
        initialNode = initialNode.getChildNode(ColoringAction.of(Colors.YELLOW));
        initialNode = initialNode.getChildNode(ColoringAction.of(Colors.BLUE));
        assertTrue(problem.goalTest(initialNode.getState()));
    }

    @Test
    void goalTestReturnsFalseForNonCorrectState() {
        ColoringProblem problem = new ColoringProblem();
        ArrayList<Colors> nonGoalState = new ArrayList<>();
        nonGoalState.add(Colors.RED);
        nonGoalState.add(Colors.RED);
        nonGoalState.add(Colors.GREEN);
        nonGoalState.add(Colors.YELLOW);
        nonGoalState.add(Colors.YELLOW);
        State<Colors> state = new ColoringState(nonGoalState);
        assertFalse(problem.goalTest(state));
    }

}