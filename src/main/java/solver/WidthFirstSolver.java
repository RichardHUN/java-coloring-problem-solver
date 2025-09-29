package solver;

import coloring.Colors;
import lombok.NoArgsConstructor;
import model.Node;
import model.Problem;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.stream.Stream;

@NoArgsConstructor
public class WidthFirstSolver<T> implements Solver<T> {
    private int numberOfVisitedNodes;

    @Override
    public Node<T> solve(Problem<T> problem) throws Exception {
        Node<T> initialNode = problem.getStartingNode();
        numberOfVisitedNodes = 1;
        Queue<Node<T>> queue = new ArrayDeque<>(initialNode.expandNode());
        while(true) {
            if(numberOfVisitedNodes > 10000 || queue.size() > 100000)
                throw new Exception("Too many nodes visited");
            assert initialNode != null;
            if (problem.goalTest(initialNode.getState())){
               return initialNode;
            }
            if (!initialNode.expandNode().isEmpty()){
                initialNode.expandNode().stream()
                        .filter(node -> !queue.contains(node))
                        .forEach(queue::add);
            }
            initialNode = queue.poll();
            numberOfVisitedNodes++;
        }
    }

    @Override
    public int getNumberOfVisitedNodes() {
        return numberOfVisitedNodes;
    }
}
