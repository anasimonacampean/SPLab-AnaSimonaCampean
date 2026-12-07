package difexample.commands;

public interface Command<T> {
    T execute();
}