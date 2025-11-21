package org.example.model;

import java.util.List;

public class Sonnet {
    private String author;
    private String title;
    private List<String> lines;

    public Sonnet() {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getLines() {
        return lines;
    }

    public void setLines(List<String> lines) {
        this.lines = lines;
    }

    @Override
    public String toString() {
        return "Sonnet{" +
                "author='" + author + '\'' +
                ", title='" + title + '\'' +
                ", lines=" + lines +
                '}';
    }
}
