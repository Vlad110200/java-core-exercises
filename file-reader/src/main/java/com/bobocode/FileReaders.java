package com.bobocode;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

/**
 * {@link FileReaders} privides an API that allow to read whole file into a {@link String} by file name.
 */
public class FileReaders {

    /**
     * Returns a {@link String} that contains whole text from the file specified by name.
     *
     * @param fileName a name of a text file
     * @return string that holds whole file content
     */
    public static String readWholeFile(String fileName) {
        try {
            URL resource = FileReaders.class.getClassLoader().getResource(fileName);
            if (resource == null) {
                throw new IllegalArgumentException("FIle not found: " + fileName);
            }

            Path path = Paths.get(resource.toURI());
            return Files.lines(path)
                    .collect(Collectors.joining("\n"));
        } catch (Exception e) {
            throw new RuntimeException("Error with reading file: " + fileName, e);
        }

    }
}
