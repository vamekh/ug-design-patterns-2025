package ge.edu.ug.patterns.behavioral.command.homeremote;

import java.util.ArrayDeque;
import java.util.Deque;

// Concrete Command: binds the "open door" button to the DoorEngine receiver.
public class DoorOpenCommand implements Command {
    private final DoorEngine doorEngine;
    // Receiver state before each execute(): undo() restores it instead of blindly calling the opposite.
    // A stack, because the same button can be pressed several times before undoing.
    private final Deque<Boolean> previousStates = new ArrayDeque<>();

    public DoorOpenCommand(DoorEngine doorEngine) {
        this.doorEngine = doorEngine;
    }

    @Override
    public void execute() {
        previousStates.push(doorEngine.isOpen());
        doorEngine.open();
    }

    @Override
    public void undo() {
        if (previousStates.pop()) {
            doorEngine.open();
        } else {
            doorEngine.close();
        }
    }
}
