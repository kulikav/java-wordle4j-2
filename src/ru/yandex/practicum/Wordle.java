package ru.yandex.practicum;


import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;



/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) {

        WordleDictionaryLoader wordleDictionaryLoader;
        WordleGame wordleGame;
        WordleDictionary dictionary = null;
        String message;

        try (FileWriter fileWriter = new FileWriter("log.txt", StandardCharsets.UTF_8, true);
             PrintWriter writer = new PrintWriter(fileWriter)) {
            writer.println("Игра запущена.");
            wordleDictionaryLoader = new WordleDictionaryLoader(writer);
            try {
                dictionary = wordleDictionaryLoader.readWordsFromFile("words_ru.txt");
            } catch (IOException e) {
                writer.println("Ошибка при чтении файла: " + e.getMessage());
                System.err.println("Ошибка выполнения программы");
                return;
            }
            wordleGame = new WordleGame(dictionary);
            System.out.println("Игра начата");
            while (wordleGame.getSteps() >= 1) {
                System.out.println("введите слово из  5 букв, для подсказки нажмите Enter");
                message = wordleGame.readAnswer();
                System.out.println(message);
            }
            if (wordleGame.getSteps() == 0) {
                System.out.println("Загаданное слово: " + wordleGame.getAnswer());
            }
        } catch (IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        }
    }

    public static void printMessage(String message) {
        System.out.println(message);
    }
}
