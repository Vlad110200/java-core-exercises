package com.bobocode;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * {@link FileStats} provides an API that allow to get character statistic based on text file. All whitespace characters
 * are ignored.
 */
public class FileStats {
    private final Map<Character, Long> characterCounts;

    private FileStats(Map<Character, Long> characterCounts) {
        this.characterCounts = characterCounts;
    }
    /**
     * Creates a new immutable {@link FileStats} objects using data from text file received as a parameter.
     *
     * @param fileName input text file name
     * @return new FileStats object created from text file
     */
    public static FileStats from(String fileName) {
        try {
            var resource = FileStats.class.getClassLoader().getResource(fileName);
            if (resource == null) {
                throw new IllegalArgumentException("Файл не знайдено: " + fileName);
            }

            URI uri = resource.toURI();
            Path path = Paths.get(uri);

            Map<Character, Long> statistics = Files.lines(path) // Стрім рядків
                    .flatMapToInt(String::chars)                // Перетворюємо рядки в стрім символів (int)
                    .mapToObj(c -> (char) c)                    // Кастуємо int в Character
                    .filter(c -> !Character.isWhitespace(c))    // Ігноруємо пробіли, таби, ентери
                    .collect(Collectors.groupingBy(             // Групуємо:
                            c -> c,                                 // Ключ - сам символ
                            Collectors.counting()                   // Значення - кількість входжень
                    ));

            return new FileStats(statistics);

        } catch (Exception e) {
            throw new FileStatsException("Помилка при читанні файлу: " + fileName, e);
        }
    }

    /**
     * Returns a number of occurrences of the particular character.
     *
     * @param character a specific character
     * @return a number that shows how many times this character appeared in a text file
     */
    public int getCharCount(char character) {
        return characterCounts.getOrDefault(character, 0L).intValue();
    }

    /**
     * Returns a character that appeared most often in the text.
     *
     * @return the most frequently appeared character
     */
    public char getMostPopularCharacter() {
        return characterCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseThrow(() -> new FileStatsException("File is empty"));
    }

    /**
     * Returns {@code true} if this character has appeared in the text, and {@code false} otherwise
     *
     * @param character a specific character to check
     * @return {@code true} if this character has appeared in the text, and {@code false} otherwise
     */
    public boolean containsCharacter(char character) {
        return characterCounts.containsKey(character);
    }
}
