package ru.yandex.practicum;

import java.util.*;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */
public class WordleGame {

    private String answer;

    private int steps;

    private WordleDictionary dictionary;

    private List<String> userAnswers = new ArrayList<>();

    private char[] rightChars = new char[]{'*', '*', '*', '*', '*'};

    private Set<Character> charsInWord = new HashSet<>();

    private Set<Character> charsNotInWord = new HashSet<>();

    Scanner scanner = new Scanner(System.in);

    String userAnswer;

    public static final int WORD_LENGTH = 5;

    public WordleGame(WordleDictionary dictionary) {

        this.dictionary = dictionary;
        this.answer = dictionary.getRandom();

        // System.out.println(answer);

        this.steps = 5;
    }


    public String readAnswer() {
        String result;
        boolean cheked = false;
        while (!cheked) {
            userAnswer = scanner.nextLine();
            userAnswer = userAnswer.trim();
            userAnswer = userAnswer.toLowerCase();
            if (userAnswer == null || userAnswer.isEmpty()) {
                userAnswer = dictionary.getHint(rightChars, charsInWord, charsNotInWord);
                System.out.println(userAnswer);
            }
            if (userAnswer.length() != WORD_LENGTH) {
                System.out.println("Слово должно состоять из " + WORD_LENGTH + " символов");
            } else if (userAnswers.contains(userAnswer)) {
                System.out.println("Вы уже вводили данный ответ");
            } else if (!dictionary.contains(userAnswer)) {
                System.out.println("Такого слова нет в словаре");
            } else {
                cheked = true;
                userAnswers.add(userAnswer);
                steps--;
            }
        }
        if (userAnswer.equals(answer)) {
            result = "Вы выйграли";
            steps = -1;
        } else {
            result = WordleDictionary.compareWords(userAnswer, answer);
            char charI;
            for (int i = 0; i < WORD_LENGTH; i++) {
                charI = userAnswer.charAt(i);
                if (result.charAt(i) == '+') {
                    rightChars[i] = charI;
                    charsInWord.add(charI);
                } else if (result.charAt(i) == '^') {
                    charsInWord.add(charI);
                } else {
                    charsNotInWord.add(charI);
                }
            }
        }

        //System.out.println(rightChars);
        //System.out.println(charsInWord);
        //System.out.println(charsNotInWord);

        return result;
    }

    public int getSteps() {
        return steps;
    }

    public String getAnswer() {
        return answer;
    }

}
