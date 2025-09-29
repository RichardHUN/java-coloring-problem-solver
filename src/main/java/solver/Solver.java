package solver;

import model.Node;
import model.Problem;

public interface Solver<T> {
    Node<T> solve(Problem<T> problem) throws Exception;

    int getNumberOfVisitedNodes();
}
