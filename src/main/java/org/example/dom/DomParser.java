package org.example.dom;

import org.example.model.Author;
import org.example.model.Sonnet;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DomParser {
    private final static Integer ZERO_INDEX = 0;

    public Sonnet parse(File file) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document doc = factory.newDocumentBuilder().parse(file);
        doc.getDocumentElement().normalize();

        Sonnet sonnet = new Sonnet();
        Author author = new Author();
        List<String> lines = new ArrayList<>();

        NodeList lastNameNodes = doc.getElementsByTagName("lastName");
        if (lastNameNodes.getLength() > 0) {
            author.setLastName(lastNameNodes.item(ZERO_INDEX).getTextContent().trim());
        }

        NodeList firstNameNodes = doc.getElementsByTagName("firstName");
        if (firstNameNodes.getLength() > 0) {
            author.setFirstName(firstNameNodes.item(ZERO_INDEX).getTextContent().trim());
        }

        NodeList nationalityNodes = doc.getElementsByTagName("nationality");
        if (nationalityNodes.getLength() > 0) {
            author.setNationality(nationalityNodes.item(ZERO_INDEX).getTextContent().trim());
        }

        NodeList yearOfBirthNodes = doc.getElementsByTagName("yearOfBirth");
        if (yearOfBirthNodes.getLength() > 0) {
            author.setYearOfBirth(Integer.parseInt(yearOfBirthNodes.item(ZERO_INDEX).getTextContent().trim()));
        }

        NodeList yearOfDeathNodes = doc.getElementsByTagName("yearOfDeath");
        if (yearOfDeathNodes.getLength() > 0) {
            author.setYearOfDeath(Integer.parseInt(yearOfDeathNodes.item(ZERO_INDEX).getTextContent().trim()));
        }

        NodeList titleNodes = doc.getElementsByTagName("title");
        if (titleNodes.getLength() > 0) {
            sonnet.setTitle(titleNodes.item(ZERO_INDEX).getTextContent().trim());
        }

        NodeList lineNodes = doc.getElementsByTagName("line");
        for (int i = 0; i < lineNodes.getLength(); i++) {
            lines.add(lineNodes.item(i).getTextContent().trim());
        }

        sonnet.setAuthor(author.getFirstName() + " " + author.getLastName());
        sonnet.setLines(lines);

        return sonnet;
    }
}
