import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // File I/O inspired by/ learnt from this thread https://stackoverflow.com/questions/326390/how-do-i-create-a-java-string-from-the-contents-of-a-file
        try {
            Lex lexer = new Lex(Files.readString(Path.of("input_given/lex1.txt")));
            // System.out.println(lexer.stream);
            String[] work_stream = lexer.stream.split("\r\n");
            System.out.println(work_stream.length);
            for (String line: work_stream){
                System.out.print(line.length());
                System.out.print(": ");
                System.out.println(line);
            }
        } catch (IOException e){
            System.out.println("IOException");
            e.printStackTrace();
        }
    }
}
