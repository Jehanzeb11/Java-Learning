
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        HashSet<String> programmingLanguages = new HashSet();
        programmingLanguages.add("Java");
        programmingLanguages.add("Java");
        programmingLanguages.add("C++");
        programmingLanguages.add("Python");
        programmingLanguages.add("JavaScript");
        
        System.out.println("Programming languages: " + programmingLanguages);

        programmingLanguages.contains("Java");

        programmingLanguages.remove("C++");

        for (String language : programmingLanguages) {
            System.out.println(language);
        }


    }
}
