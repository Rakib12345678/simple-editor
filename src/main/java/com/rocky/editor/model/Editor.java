package com.rocky.editor.model;
public class Editor {
    private String content = "";
    private History history = new History();

    public void type(String text) {
        content += text;
        history.save(save()); // save snapshot after every change
    }

    public String getContent() {
        return content;
    }

    public Snapshot save() {
        return new Snapshot(content);
    }

    public void undo() {
        Snapshot previous = history.undo();
        if (previous != null) {
            restore(previous);
        }
    }

    public void redo() {
        Snapshot next = history.redo();
        if (next != null) {
            restore(next);
        }
    }

    private void restore(Snapshot snapshot) {
        content = snapshot.getContent();
    }
}
