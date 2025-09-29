package coloring;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
class ColoringStateTest {

    @Test
    public void testValidStateCreation() {
        List<Colors> colors = Arrays.asList(Colors.RED, Colors.GREEN, Colors.BLUE, Colors.RED, null);
        ColoringState state = new ColoringState(colors);
        assertNotNull(state);
        assertEquals(5, state.getAsList().size());
        for (int i = 0; i < colors.size(); i++) {
            assertEquals(colors.get(i), state.getAsList().get(i));
        }
    }

    @Test
    public void testInvalidStateCreation_WrongSize() {
        List<Colors> colors = Arrays.asList(Colors.RED, Colors.GREEN); // Only 2 colors instead of 5
        assertThrows(IllegalArgumentException.class, () -> new ColoringState(colors));
    }
  
}