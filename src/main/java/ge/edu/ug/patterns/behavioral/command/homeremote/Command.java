package ge.edu.ug.patterns.behavioral.command.homeremote;

// Command: a request turned into an object, so the invoker can store, repeat and reverse it.
public interface Command {
    void execute();

    // Reverts exactly what the last execute() changed.
    void undo();
}
