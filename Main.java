
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

       ArrayList<String> fruits = new ArrayList<>();

         fruits.add("Apple");
          fruits.add("Banana");
          fruits.add("Cherry");
    
          System.out.println("Fruits: " + fruits);

          fruits.remove(1);

          System.out.println("Fruits: " + fruits);

          fruits.set(1, "Orange");

          System.out.println("Fruits: " + fruits);

          System.out.println("Fruits: " + fruits.size());

          System.out.println("Fruits: " + fruits.get(1));

          System.out.println("Fruits: " + fruits.contains("Cherry"));

          System.out.println("Fruits: " + fruits.indexOf("Cherry"));

          System.out.println("Fruits: " + fruits.isEmpty());

          System.out.println("Fruits: " + fruits.toArray());

          System.out.println("Fruits: " + fruits.toString());

          System.out.println("Fruits: " + fruits.subList(0, 2));

          System.out.println("Fruits: " + fruits.clone());

          for (String fruit : fruits) {
              System.out.println("Fruit: " + fruit);
          }

    }
}
