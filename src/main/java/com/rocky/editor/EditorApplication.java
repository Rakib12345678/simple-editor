package com.rocky.editor;

import com.rocky.editor.model.Editor;
import com.rocky.editor.model.History;
import com.rocky.editor.model.Snapshot;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EditorApplication {

	public static void main(String[] args) {
		Editor editor = new Editor();

		editor.type("Hello");
		editor.type(" World");

		System.out.println("Current: " + editor.getContent()); // Hello World

		editor.undo();
		System.out.println("After Undo: " + editor.getContent()); // Hello

		editor.redo();
		System.out.println("After Redo: " + editor.getContent()); // Hello World
	}

}
