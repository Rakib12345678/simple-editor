package com.rocky.editor.model;

import java.util.Stack;

public class History {
    private Stack<Snapshot> undoStack = new Stack<>();
    private Stack<Snapshot> redoStack = new Stack<>();

    // Save a snapshot after each change
    public void save(Snapshot snapshot) {
        undoStack.push(snapshot);
        redoStack.clear(); // clear redo history after new action
    }

    // Undo returns the previous snapshot, updates redo stack
    public Snapshot undo() {
        if (!undoStack.isEmpty()) {
            Snapshot last = undoStack.pop();
            redoStack.push(last);
            // Return the new top of undo stack (previous state)
            if (!undoStack.isEmpty()) {
                return undoStack.peek();
            } else {
                return new Snapshot(""); // empty document
            }
        }
        return null; // nothing to undo
    }

    // Redo returns the snapshot from redo stack
    public Snapshot redo() {
        if (!redoStack.isEmpty()) {
            Snapshot snapshot = redoStack.pop();
            undoStack.push(snapshot);
            return snapshot;
        }
        return null; // nothing to redo
    }
}
