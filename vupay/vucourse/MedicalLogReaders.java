/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vupay.vucourse;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author faisaabdiahmadhussein
 */
public class MedicalLogReaders {

    public static void main(String[] args) {
    File medicalLogFile = new File("C:/Users/Ina/Desktop/a/medicalLog.txt.rtfd"); // ama absolute path

        BufferedReader reader = null;

        try {
//            String medicalLogFile = null;
            // Akhri file-ka
            reader = new BufferedReader(new FileReader(medicalLogFile));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
    }
}
}
