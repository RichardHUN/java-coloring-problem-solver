package solver;

import lombok.NoArgsConstructor;
import model.Node;
import model.Problem;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

@NoArgsConstructor
public class DepthFirstSolver<T> implements Solver<T> {
    private int numberOfVisitedNodes;

    @Override
    public Node<T> solve(Problem<T> problem) throws Exception {
        Node<T> initialNode = problem.getStartingNode();
        numberOfVisitedNodes = 1;
        //Queue<Node<T>> queue = new ArrayDeque<>(initialNode.expandNode());
        Stack<Node<T>> stack = new Stack<>();
        while(true) {
            if(numberOfVisitedNodes > 10000 || stack.size() > 100000)
                throw new Exception("Too many nodes visited");
            assert initialNode != null;
            if (problem.goalTest(initialNode.getState())){
                return initialNode;
            }
            if (!initialNode.expandNode().isEmpty()){
                initialNode.expandNode().stream()
                        .filter(node -> !stack.contains(node))
                        .forEach(stack::add);
            }
            initialNode = stack.pop();
            numberOfVisitedNodes++;
        }
    }

    @Override
    public int getNumberOfVisitedNodes() {
        return numberOfVisitedNodes;
    }
}
