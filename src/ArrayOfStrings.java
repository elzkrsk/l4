import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayOfStrings {
    private final ArrayList<String> strings;
    public ArrayOfStrings() {
        this.strings = new ArrayList<>();
    }
    public ArrayOfStrings(ArrayList<String> strings) {this.strings = strings;}
    public ArrayList<String> getArrayOfSortedStringsFromFile(File file) {
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
                strings.add(line);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        Collections.sort(strings);
        return strings;
    }
}
