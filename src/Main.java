import java.io.*;
import java.util.*;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true){
            OnBlocks onBlocks = new OnBlocks(scanner.nextLine().trim());
            if(onBlocks.getCommand().equalsIgnoreCase("exit")) break;
            if(onBlocks.getCommand().isEmpty()) continue;
        }
    }
}