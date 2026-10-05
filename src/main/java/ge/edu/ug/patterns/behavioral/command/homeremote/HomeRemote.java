package ge.edu.ug.patterns.behavioral.command.homeremote;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

// Invoker: knows only the Command interface, not a single device class.
public class HomeRemote {
    private final Command[] slots;
    private final Deque<Command> undoHistory = new ArrayDeque<>();
    private final Deque<Command> redoHistory = new ArrayDeque<>();

    public HomeRemote(int slotCount) {
        slots = new Command[slotCount];
        Arrays.fill(slots, new NoCommand());
    }

    // Buttons are configured at runtime by the client.
    public void setCommand(int slot, Command command) {
        slots[slot] = command;
    }

    public void press(int slot) {
        slots[slot].execute();
        undoHistory.push(slots[slot]);
        redoHistory.clear(); // a new action makes the undone branch unreachable
    }

    public void undoLast() {
        if (!undoHistory.isEmpty()) {
            Command command = undoHistory.pop();
            command.undo();
            redoHistory.push(command);
        }
    }

    public void redoLast() {
        if (!redoHistory.isEmpty()) {
            Command command = redoHistory.pop();
            command.execute();
            undoHistory.push(command);
        }
    }
}
