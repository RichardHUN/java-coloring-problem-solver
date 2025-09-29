package solver;

import coloring.ColoringProblem;
import coloring.Colors;
import model.Problem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WidthFirstSolverTest {

    @Test
    void solve() throws Exception {
        Problem<Colors> problem = new ColoringProblem();
        assertTrue( problem.goalTest( new WidthFirstSolver<Colors>().solve(problem).getState() ) );
    }
}