import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CWH_V111_FileHandling {
    static void main(String[] args) {

        //Code to Creat New file
        File myFile = new File("cwh111file.txt");
        try {
            myFile.createNewFile();
        } catch (IOException e) {
            System.out.println("Unable to Creat this file");
            throw new RuntimeException(e);
           }

        //Code to write a File
        try {
            FileWriter fileWriter = new FileWriter("cwh111file.txt");
            fileWriter.write("This is our 1st file from this java Course\nOkay now Byee!!");
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
         // Reading a File
            File myFile2 = new File("cwh111file.txt");
        try {
            Scanner sc = new Scanner(myFile2);
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

         // Deleting a File
        File myFile3 = new File("cwh111file.txt");
        if (myFile3.delete()){
            System.out.println(myFile.getName() + " is deleted");
        }
        else {
            System.out.println("Some error occurred while deleting the file ");
        }
    }
}
