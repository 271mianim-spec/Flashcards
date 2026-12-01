import java.io.*;
import java.util.*;

public class FlashCard
{
    public static HashMap<String, String> map = new HashMap<String, String>();
    public static String fileName = "data/numbers.txt";

    public static void main(String[] args) throws IOException
    {
        // Create your map, you can assume it will always be <String, String>

        // Set up file reading   

        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        info.nextLine();

        map.put(keyInfo,valueInfo);

        
        String key;
        String value;

        boolean done = false;
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            if (!info.hasNext()) {
                done = true;
                continue;
            }

            key = info.next();
            value = info.next();
            map.put(key,value);

//            if (!info.hasNextLine()) {
//                done = true;
//                continue;
//            }

            info.nextLine();


            
            //Add the <key, value> pair to the map
            
        }

        Scanner scan = new Scanner(System.in);

        menu(scan);


    }

    public static void menu(Scanner scan) {
        while (true) {
            String menu = "~~~~\n";
            menu += "Flashcards Menu\n\n";
            menu += "1 - Flashcards\n";
            menu += "2 - Quiz\n";
            menu += "3 - Exit\n";
            menu += "~~~~\n";
            System.out.println(menu);
            System.out.print("What would you like to do? > ");
            String choice = scan.nextLine();
            if (choice.equals("1")) {
                System.out.println();
                System.out.println("Enter \"back\" to go back to the menu");
                flashcards(scan);
            } else if (choice.equals("2")) {

            } else if (choice.equals("3")) {
                System.exit(0);
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    public static void flashcards(Scanner scan) {
        // Interact with user, getting keys and displaying value
        while (true) {
            System.out.print("Enter a flashcard key (\"back\" to exit) > ");
            String userResponse = scan.nextLine();
            if (userResponse.equalsIgnoreCase("back")) {
                return;
            } else {
                String keyValue = map.get(userResponse);
                if (keyValue != null) {
                    System.out.println(userResponse+" - "+keyValue);
                } else {
                    System.out.println("No information available for "+userResponse);
                    System.out.print("What is the value of this key? (enter \"cancel\" to cancel) > ");
                    String value = scan.nextLine();
                    if (value.equalsIgnoreCase("cancel")) {
                        continue;
                    }

                    FileWriter f = null;
                    try {
                        f = new FileWriter(fileName, true);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    PrintWriter p = new PrintWriter(f);
                    p.println(userResponse+"#"+value);
                    p.close();
                    map.put(userResponse,value);
                    System.out.println("Flashcard added!");
                }
            }
        }
    }

    public static void quiz(Scanner scan) {
        System.out.print("You will be asked 10 questions.");
        // keySet() source = https://www.w3schools.com/java/ref_hashmap_keyset.asp
        String[] keys = map.keySet().toArray(new String[0]);
        Random rand = new Random();
        while (true) {
            int randomKeyInt = rand.nextInt(0, keys.length-1);
            String key = keys[randomKeyInt];
        }
    }
} 
