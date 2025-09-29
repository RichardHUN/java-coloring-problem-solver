package coloring;

import model.Action;
import model.Node;
import model.Problem;
import model.State;

import java.util.ArrayList;
import java.util.List;

public class ColoringNode extends Node<Colors> {
    private final Problem<Colors> problem;

    public ColoringNode(State<Colors> state, Node<Colors> parent, Action<Colors> action) {
        super(state, new ColoringProblem(), parent, action);
        this.problem = new ColoringProblem();
    }


    @Override
    public Node<Colors> getChildNode(Action<Colors> action) {
        return new ColoringNode(problem.result(this.getState(), action), this, action);
    }

    @Override
    public List<Node<Colors>> expandNode() {
        if(!this.getState().getAsList().contains(null)){
            return new ArrayList<>();
        }
        ArrayList<Node<Colors>> children = new ArrayList<Node<Colors>>();
        for (Colors color: ColoringAction.getAllActions()){
            Action<Colors> action = new ColoringAction(color);
            Node<Colors> childNode = this.getChildNode(action);
            children.add(childNode);
        }
        return children;
    }

    /**
     * Compares this object with the specified object for order.  Returns a
     * negative integer, zero, or a positive integer as this object is less
     * than, equal to, or greater than the specified object.
     *
     * <p>The implementor must ensure {@link Integer#signum
     * signum}{@code (x.compareTo(y)) == -signum(y.compareTo(x))} for
     * all {@code x} and {@code y}.  (This implies that {@code
     * x.compareTo(y)} must throw an exception if and only if {@code
     * y.compareTo(x)} throws an exception.)
     *
     * <p>The implementor must also ensure that the relation is transitive:
     * {@code (x.compareTo(y) > 0 && y.compareTo(z) > 0)} implies
     * {@code x.compareTo(z) > 0}.
     *
     * <p>Finally, the implementor must ensure that {@code
     * x.compareTo(y)==0} implies that {@code signum(x.compareTo(z))
     * == signum(y.compareTo(z))}, for all {@code z}.
     *
     * @param o the object to be compared.
     * @return a negative integer, zero, or a positive integer as this object
     * is less than, equal to, or greater than the specified object.
     * @throws NullPointerException if the specified object is null
     * @throws ClassCastException   if the specified object's type prevents it
     *                              from being compared to this object.
     * @apiNote It is strongly recommended, but <i>not</i> strictly required that
     * {@code (x.compareTo(y)==0) == (x.equals(y))}.  Generally speaking, any
     * class that implements the {@code Comparable} interface and violates
     * this condition should clearly indicate this fact.  The recommended
     * language is "Note: this class has a natural ordering that is
     * inconsistent with equals."
     */
    @Override
    public int compareTo(Node<Colors> o) {
        return this.getPathCost() - o.getPathCost();
    }
}
