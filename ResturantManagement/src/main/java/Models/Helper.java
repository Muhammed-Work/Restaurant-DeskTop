/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Moha
 */
public   class Helper {
    
public static List<String> ReadAllLines(String FILE_NAME) {
    List<String> fileLines = new ArrayList<>();
    File file = new File(FILE_NAME);

    if (!file.exists()) {
        System.err.println("File does not exist: " + FILE_NAME);
        return fileLines; // Return an empty list instead of null
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = reader.readLine()) != null) {
            fileLines.add(line);
        }
    } catch (IOException e) {
        System.err.println("Error reading the file: " + FILE_NAME);
        e.printStackTrace();
    }

    return fileLines;
}

    
public static String ReadLine(int ID,String FILE_NAME){
    try {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            // If the file does not exist, return null
            return null;
        }

        // Read the file line by line
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] Data = line.split(",");
                int Id = Integer.parseInt(Data[0].trim()); // Parse the ID from the line
                if (Id == ID) {
                    // If the ID matches, create a Meal object and populate it
                    return line;// Exit the loop as we've found the matching meal
                }
            }
            return null;
        }
    } catch (IOException | NumberFormatException e) {
        e.printStackTrace();
        return null;
    }
}
    
            
   public static boolean updateLineInFile(int ID, String newLineContent, String FILE_NAME) {
        File file = new File(FILE_NAME);
        List<String> fileLines = new ArrayList<>();

        try {
            if (!file.exists()) {
                System.out.println("File does not exist: " + FILE_NAME);
                return false;
            }

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileLines.add(line);
                }
            }
            
             String[] Data ;
            for(int i=0;i<fileLines.size();i++){
                Data = fileLines.get(i).split(",");
               if(Integer.parseInt(Data[0])==ID){
                   //tempIndex=i;
                   fileLines.set(i , newLineContent);
               } 
            }

            

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (String fileLine : fileLines) {
                    writer.write(fileLine);
                    writer.newLine();
                }
            }

            System.out.println("Line updated successfully.");
            return true;
        } catch (Exception e) {
            System.err.println("An error occurred while updating the file: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    
      public static int addLineToFile(String newLineContent, String FILE_NAME) {
        try {
            File file = new File(FILE_NAME);

            // Step 1: Create the file if it doesn't exist
            if (!file.exists()) {
                file.createNewFile();
            }

            // Step 2: Determine the next ID
            int nextId = 0;

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                String lastLine = null;

                while ((line = reader.readLine()) != null) {
                    lastLine = line;
                }

                if (lastLine != null) {
                    String[] lastLineData = lastLine.split(",");
                    nextId = Integer.parseInt(lastLineData[0]) + 1;
                }
            }

            // Step 3: Append the new line with the next ID
            String formattedLine = nextId + "," + newLineContent;

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                writer.write(formattedLine);
                writer.newLine(); // Ensure proper line separation
            }

            System.out.println("Line created successfully.");
            return nextId;
        } catch (IOException | NumberFormatException e) {
            System.err.println("An error occurred while adding the line: " + e.getMessage());
            e.printStackTrace();
            return -1;
        }
    }
}

