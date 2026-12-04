import java.io.*;
import java.util.*;

public class FlashCard
{
    public static HashMap<String, String> map = new HashMap<String, String>();
    public static String fileName; // "data/numbers.txt"

    public static FileReader fin;

    public static void main(String[] args) throws IOException
    {
        // Create your map, you can assume it will always be <String, String>

        // Set up file reading
        Scanner inputScanner = new Scanner(System.in);
        while(fileName == null) {

            System.out.print("Which file would you like to use for your flashcards? (use \"numbers\" if unsure) > ");
            String userProvidedFileName = inputScanner.nextLine();
            try {
                fin = new FileReader("data/"+userProvidedFileName+".txt");
                fileName = "data/"+userProvidedFileName+".txt";
            } catch (FileNotFoundException e) {
                System.out.println("This file does not exist!");
            }
        }


        System.out.println();



        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String type1 = info.next();
        String type2 = info.next();
        info.nextLine();
        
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

            if (info.hasNextLine()) {
                info.nextLine();
            }

        }

        info.close();

        menu(inputScanner);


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
                if (map.isEmpty()) {
                    System.out.println("No flashcards available! Add flashcards first before playing");
                    continue;
                }
                quiz(scan);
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
            } else if (userResponse.isBlank()) {
                System.out.print("No Key Provided");
                continue;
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
        System.out.println("You will be asked 10 questions.");
        // keySet() source = https://www.w3schools.com/java/ref_hashmap_keyset.asp
        String[] keys = map.keySet().toArray(new String[0]);
        Random rand = new Random();

        int questionsLeft = 10;
        int questionsCorrect = 0;
        while (questionsLeft > 0) {
            int randomKeyInt = rand.nextInt(keys.length);
            String key = keys[randomKeyInt];

            System.out.print("What is the answer to \""+key+"\"? > ");
            String userAnswer = scan.nextLine().trim();
            String correctAnswer = map.get(key);
            if (userAnswer.equalsIgnoreCase(correctAnswer.trim())) {
                questionsCorrect++;
                System.out.println("You are correct!");
            } else {
                System.out.println("You are incorrect");
                System.out.println("The answer was \""+correctAnswer+"\"");
            }

            questionsLeft--;
        }

        System.out.println();
        System.out.println("You got a "+questionsCorrect+"/10");
    }
} 
