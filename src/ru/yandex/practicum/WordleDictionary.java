package ru.yandex.practicum;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/*
этот класс содержит в себе список слов List<String>
    его методы похожи на методы списка, но учитывают особенности игры
    также этот класс может содержать рутинные функции по сравнению слов, букв и т.д.
 */
public class WordleDictionary {

    List<String> words;
    private final Set<String> wordsSet;

    public WordleDictionary(List<String> words) {
        this.words = words;
        this.wordsSet = new HashSet<>(words);
    }

    public static String compareWords(String userAnswer, String answer) {
        char[] chars = new char[WordleGame.WORD_LENGTH];
        for (int i = 0; i < WordleGame.WORD_LENGTH; i++) {
            if (userAnswer.charAt(i) == answer.charAt(i)) {
                chars[i] = '+';

            } else if (answer.indexOf(userAnswer.charAt(i)) != -1) {
                chars[i] = '^';
            } else {
                chars[i] = '-';
            }
        }
        return new String(chars);
    }

    public String getRandom() {
        Random random = new Random();
        int randomIndex = random.nextInt(words.size());
        return words.get(randomIndex);
    }

    public boolean contains(String word) {
        return wordsSet.contains(word);
    }

    public String getHint(char[] rightChars, Set<Character> charsInWord, Set<Character> charsNotInWord) {
        String hint;
        boolean check;
        while (true) {
            check = true;
            hint = getRandom();
            for (int i = 0; i < WordleGame.WORD_LENGTH; i++) {
                if (rightChars[i] != '*' & hint.charAt(i) != rightChars[i]) {
                    check = false;
                    break;
                }
            }
            if (!check) {
                continue;
            }
            for (char charI : charsInWord) {
                if (hint.indexOf(charI) == -1) {
                    check = false;
                    break;
                }
            }
            if (!check) {
                continue;
            }
            for (char charI : charsNotInWord) {
                if (hint.indexOf(charI) != -1) {
                    check = false;
                    break;
                }
            }
            if (!check) {
                continue;
            }
            return hint;
        }
    }

}
