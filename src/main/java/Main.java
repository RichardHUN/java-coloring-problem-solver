import coloring.ColoringAction;
import coloring.ColoringProblem;
import coloring.ColoringState;
import coloring.Colors;
import model.Node;
import model.Problem;
import model.State;
import solver.BackTrackSolver;
import solver.DepthFirstSolver;
import solver.Solver;
import solver.WidthFirstSolver;

public class Main {
    public static void main(String[] args) {

        try {
            Solver<Colors> solver = BackTrackSolver.getInstance();
            Node<Colors> solvedNode = solver.solve(new ColoringProblem());
            System.out.println(solvedNode);
            System.out.println(solver.getNumberOfVisitedNodes());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
