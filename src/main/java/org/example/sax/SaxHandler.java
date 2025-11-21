package org.example.sax;

import org.example.model.Author;
import org.example.model.Sonnet;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.jar.Attributes;

public class SaxHandler extends DefaultHandler {
    private Sonnet sonnet;
    private List<String> lines;
    private Author author;

    private boolean isLastName;
    private boolean isFirstName;
    private boolean isNationality;
    private boolean isYearOfBirth;
    private boolean isYearOfDeath;
    private boolean isTitle;
    private boolean isLine;

    @Override
    public void startElement(String uri, String localName, String qName, org.xml.sax.Attributes attributes) throws SAXException {
        if (qName.equals("sonnet")) {
            sonnet = new Sonnet();
        }
        if (qName.equals("author")) {
            author = new Author();
        }
        if (qName.equals("lastName")) {
            isLastName = true;
        }
        if (qName.equals("firstName")) {
            isFirstName = true;
        }
        if (qName.equals("nationality")) {
            isNationality = true;
        }
        if (qName.equals("yearOfBirth")) {
            isYearOfBirth = true;
        }
        if (qName.equals("yearOfDeath")) {
            isYearOfDeath = true;
        }
        if (qName.equals("title")) {
            isTitle = true;
        }
        if (qName.equals("lines")) {
            lines = new ArrayList<>();
        }
        if (qName.equals("line")) {
            isLine = true;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        if (isLastName) {
            author.setLastName(String.valueOf(ch, start, length));
            isLastName = false;
        }
        if (isFirstName) {
            author.setFirstName(String.valueOf(ch, start, length));
            isFirstName = false;
        }
        if (isNationality) {
            author.setNationality(String.valueOf(ch, start, length));
            isNationality = false;
        }
        if (isYearOfBirth) {
            author.setYearOfBirth(Integer.valueOf(String.valueOf(ch, start, length)));
            isYearOfBirth = false;
        }
        if (isYearOfDeath) {
            author.setYearOfDeath(Integer.valueOf(String.valueOf(ch, start, length)));
            isYearOfDeath = false;
        }
        if (isTitle) {
            sonnet.setTitle(String.valueOf(ch, start, length));
            isTitle = false;
        }
        if (isLine) {
            lines.add(String.valueOf(ch, start, length));
            isLine = false;
        }
    }

    public Sonnet getSonnet() {
        return sonnet;
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        if (qName.equals("author")) {
            sonnet.setAuthor(author.getFirstName() + " " + author.getLastName());
        }
        if (qName.equals("lines")) {
            sonnet.setLines(lines);
        }

    }
}
