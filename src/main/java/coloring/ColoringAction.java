package coloring;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import model.Action;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
public class ColoringAction extends Action<Colors> {
    @Getter
    private static final List<Colors> allActions = Arrays.stream(Colors.values()).toList();
    @Setter
    private Colors color;

    @Override
    public Colors getAction() {
        return color;
    }

    public static ColoringAction of(Colors color) {
            return new ColoringAction(color);
        }

    public static List<Action<Colors>> getActions() {
        return allActions.stream().map(ColoringAction::new).collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "ColoringAction{" +
                "color=" + color +
                '}';
    }
}