package model;

import lombok.Builder;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

//@Builder
@Getter
public abstract class Node<T> implements Comparable<Node<T>> {
    @SuppressWarnings("rawtypes")
    protected static Problem problem;
    private final State<T> state;
    private final Node<T> parent;
    private final Action<T> action;
    private final int pathCost;
    private final int depth;


    public Node(State<T> state, Problem<T> problem, Node<T> parent, Action<T> action){
        this.state = state;
        this.parent = parent;
        this.action = action;
        Node.problem = problem;
        if(parent == null){
            this.pathCost = 0;
            this.depth = 0;
        } else {
            this.pathCost = parent.getPathCost() + problem.pathCost(parent.getState(), action);
            this.depth = parent.getDepth() + 1;
        }
    }

    public abstract Node<T> getChildNode(Action<T> action);

    public abstract List<Node<T>> expandNode();

    public List<Node<T>> getPathFromRoot(){
        List<Node<T>> path = new ArrayList<>();
        for(Node<T> n = this; n != null; n = n.getParent()){
            path.add(0, n);
        }
        return path;
    };

    public List<Action<T>> getSolution(){
        List<Action<T>> actions = new ArrayList<>();
        for(Node<T> n = this; n.getParent() != null; n = n.getParent()){
            actions.add(0, n.getAction());
        }
        return actions;
    }

    @Override
    public String toString() {
        return "Node{" +
                "state=" + state +
                ", parent=" + parent.state +
                ", action=" + action +
                ", pathCost=" + pathCost +
                ", depth=" + depth +
                '}';
    }
}
