package Random;

import Tests.BaseTest;
import com.github.dockerjava.api.model.Device;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class Random extends BaseTest {
    private static final String FILE_PATH = returnFilePath();
    private static Set<String>  generatedUsers = new HashSet<>();
    private static  String user;
  //  Method to generate a random user (e.g., username)
    public static String GeneratingRandomStringBounded(int length) {

        int Length = length;
        boolean useLetters = false;
        boolean useNumbers = true;
        String generatedString = RandomStringUtils.random(Length, useLetters, useNumbers);
        return generatedString;
    }

    //
       public static String GenerateRandomUserName() {
           String userName;
           if(device.equalsIgnoreCase("IOS"))
        {
            userName = "autoqa" + GeneratingRandomStringBounded(3);

        }
        else {
               userName = "autot" + GeneratingRandomStringBounded(3);
           }
                   return userName;

           }

    // Method to ensure the generated user is unique
    public static String generateUniqueUser() {
        // Load existing users from file
        loadGeneratedUsers();
         user = GenerateRandomUserName();
        // Check if the user is already in the set
        while (generatedUsers.contains(user)) {
            // If it already exists, generate a new user
            user = GenerateRandomUserName();
        }
        // Add the new unique user to the set
        generatedUsers.add(user);
        // display the users in the set
//        for (String value : generatedUsers) {
//            System.out.println("The Users in the HashSet are : " + value);        }

        // Save newly generated users to file
        saveGeneratedUsers();
        return user;
    }


    // Load previously generated users from file
    public static void loadGeneratedUsers() {
        File file = new File(FILE_PATH);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    generatedUsers.add(line.trim());// Add each user from file to the set
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Save newly generated users to file (append to the file)
    public static void saveGeneratedUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
                writer.write(user);
                writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String returnFilePath(){
        String FILE_PATH;
        if(device.equalsIgnoreCase("IOS")) {

            FILE_PATH = "generated_users_IOS.txt";
        }
        else {
            FILE_PATH = "generated_users.txt";
        }

        return    FILE_PATH;
    }




}
