import java.io.File;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayOfStrings arrayOfStrings = new ArrayOfStrings();
        File file = new File("src//data.txt");
        ArrayList<String> sortedStrings = arrayOfStrings.getArrayOfSortedStringsFromFile(file);
        System.out.println(sortedStrings);
    }
}