package org.example;

import org.example.dom.DomParser;
import org.example.model.Sonnet;
import org.example.sax.SaxHandler;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParserConfigurationException, SAXException, IOException {
        System.out.println("""
                Выберите способ парсинга:
                1. SAX
                2. DOM
                """);
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        Sonnet sonnet = null;
        switch (choice) {
            case 1 -> {
                SAXParserFactory factory = SAXParserFactory.newInstance();
                SAXParser saxParser = factory.newSAXParser();
                SaxHandler handler = new SaxHandler();
                saxParser.parse(new File("raw.xml"), handler);
                sonnet = handler.getSonnet();
            }
            case 2 -> {
                DomParser domParser = new DomParser();
                sonnet = domParser.parse(new File("raw.xml"));
            }
            default -> System.out.println("Введите 1 или 2");
        }
        if (sonnet != null) {
            String fileName = createFileName(sonnet);
            writeLinesToFile(sonnet, fileName);
            System.out.println("Файл создан: " + fileName);
            System.out.println("Содержимое сонета:");
            System.out.println(sonnet);
        } else {
            System.out.println("Ошибка: не удалось распарсить сонет");
        }
        scanner.close();
    }

    private static String createFileName(Sonnet sonnet) {
        String author = sonnet.getAuthor();
        String title = sonnet.getTitle();

        String[] nameParts = author.split(" ");
        String firstName = nameParts.length > 0 ? nameParts[0] : "Unknown";
        String lastName = nameParts.length > 0 ? nameParts[1] : "Author";

        String safeTitle = title.replaceAll("[^a-zA-Z0-9.-]", "_");

        return firstName + "_" + lastName + "_" + safeTitle + ".txt";
    }

    private static void writeLinesToFile(Sonnet sonnet, String fileName) throws IOException {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (String line : sonnet.getLines()) {
                writer.write(line + "\n");
            }
        }
    }
}