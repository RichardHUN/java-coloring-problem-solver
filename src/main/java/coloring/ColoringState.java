package coloring;

import lombok.Getter;
import model.State;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class ColoringState extends State<Colors> {
    @Getter
    private static final int numberOfColorables = 5;
    private static final Predicate<List<Colors>> noColorsAfterNull =
            colors -> {
                boolean nullFound = false;
                for (Colors color : colors) {
                    if (color == null) {
                        nullFound = true;
                    } else if (nullFound && color != null) {
                        return false;
                    }
                }
                return true;
            };
    private static final Predicate<List<Colors>> constraints =
            colors -> (
                    colors.size() == numberOfColorables
                        &&
                    noColorsAfterNull.test(colors)
                    )
            /*colors -> (
                    colors.get(0) != colors.get(1)
                            &&
                    colors.get(1) != colors.get(2)
                            &&
                    colors.get(2) != colors.get(3)
                    &&
                    colors.get(1) != colors.get(3)
            )*/;

    public ColoringState(List<Colors> state) {
        super(state, numberOfColorables, constraints);
    }

    public ColoringState(Colors... colors) {
        super(Arrays.stream(colors).toList(), numberOfColorables, constraints);
    }

}
