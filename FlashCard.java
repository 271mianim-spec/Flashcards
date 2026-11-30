import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> map = new HashMap<String, String>();
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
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

            }

            key = info.next();
            value = info.next();
            map.put(key,value);

            if (!info.hasNextLine()) {
                done = true;
                continue;
            }

            info.nextLine();


            
            //Add the <key, value> pair to the map
            
        }

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        while (true) {
            String userResponse = scan.nextLine();
            if (userResponse.equals("exit")) {
                return;
            } else {
                String keyValue = map.get(userResponse);
                if (keyValue != null) {
                    System.out.println(userResponse+" - "+keyValue);
                }
            }
        }
    }
} 
