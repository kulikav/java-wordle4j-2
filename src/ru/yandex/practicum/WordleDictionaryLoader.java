package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {

    PrintWriter writer;

    public WordleDictionaryLoader(PrintWriter writer) {
        this.writer = writer;
    }

    public WordleDictionary readWordsFromFile(String filePath) throws IOException {

        List<String> words = new ArrayList<>();

        try (FileReader fileReader = new FileReader(filePath, StandardCharsets.UTF_8);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && (line.length() == WordleGame.WORD_LENGTH)) {
                    line = line.toLowerCase();
                    line = line.replace('ё', 'е');
                    words.add(line);
                }
            }
        }
        return new WordleDictionary(words);
    }

}

