package solver;

import model.Node;
import model.Problem;

import java.util.List;

public class BackTrackSolver<T> implements Solver<T> {
    private static int numberOfVisitedNodes = 0;
    private static BackTrackSolver instance;
    private static boolean created = false;

    private BackTrackSolver() {}

    public static BackTrackSolver getInstance() {
        if(!created){
            instance = new BackTrackSolver();
            created = true;
        }
        return instance;
    }

    @Override
    public Node<T> solve(Problem<T> problem) throws Exception {
        return backtrack(problem.getStartingNode(), problem);
    }

    private Node<T> backtrack(Node<T> node, Problem<T> problem) throws Exception {
        if(problem.goalTest(node.getState())){
            return node;
        }
        List<Node<T>> expandedNodes = node.expandNode();
        if(expandedNodes.isEmpty()){
            return null;
        }
        for(Node<T> child : expandedNodes){
            numberOfVisitedNodes++;
            Node<T> result = backtrack(child, problem);
            if(result == null){
                continue;
            }
            return result;
        }
        return null;
    }

    @Override
    public int getNumberOfVisitedNodes() {
        return numberOfVisitedNodes;
    }
}
