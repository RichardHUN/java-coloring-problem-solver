package model;

import java.util.List;

public abstract class Action<T> {
    /*@SuppressWarnings("rawtypes")
    private static List actions;
    private Problem<T> problem;*/

    public abstract T getAction();
}
