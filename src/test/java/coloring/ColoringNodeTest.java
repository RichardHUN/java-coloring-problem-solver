package coloring;

import model.Action;
import model.Node;
import model.State;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
class ColoringNodeTest {

    @Test
    public void testGetChildNode() {
        State<Colors> initialState = new ColoringProblem().getInitialState();
        Node<Colors> rootNode = new ColoringNode(initialState, null, null);

        Action<Colors> action = new ColoringAction(Colors.RED);
        Node<Colors> childNode = rootNode.getChildNode(action);

        assertNotNull(childNode);
        assertEquals(Colors.RED, childNode.getState().getAsList().get(0));
        assertNull(childNode.getState().getAsList().get(1));
    }

    @Test
    public void testExpandNode() {
        State<Colors> initialState = new ColoringProblem().getInitialState();
        Node<Colors> rootNode = new ColoringNode(initialState, null, null);

        var children = rootNode.expandNode();
        assertEquals(Colors.values().length, children.size());
        HashSet<Colors> allColors = new HashSet<>(ColoringAction.getAllActions());
        for (Node<Colors> node : children) {
            assertTrue( allColors.contains( node.getAction().getAction() ) );
            allColors.remove( node.getAction().getAction() );
        }
    }
  
}