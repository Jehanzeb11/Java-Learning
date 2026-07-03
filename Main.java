
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

       HashMap<String, String> countries = new HashMap<>();
       countries.put("Pakistan", "Islamabad");
       countries.put("India", "New Delhi");     
       countries.put("Turkey", "Ankara");

       System.out.println("Countries: " + countries);
       System.out.println("Capital of Pakistan: " + countries.get("Pakistan"));
       System.out.println("Capital of India: " + countries.get("India"));
       System.out.println("Capital of Turkey: " + countries.get("Turkey"));

       for (HashMap.Entry<String, String> entry : countries.entrySet()) {
    System.out.println(
        "Country: " + entry.getKey() +
        ", Capital: " + entry.getValue()
    );
}

    }
}
