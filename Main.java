import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) throws IOException {

        Path path = Path.of("newJson.json");

        if (Files.notExists(path)){
            Files.createFile(path);
            System.out.println("file created");
        }else {
            System.out.println("file already existed");
        }

        Files.writeString(path, "my name is banushan");
    }

}