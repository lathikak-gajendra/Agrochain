package reports;

import java.io.FileWriter;
import java.io.IOException;

public class PDFExporter {

    public void exportReport(String fileName, String content) {

        try {

            FileWriter writer = new FileWriter(fileName + ".txt");

            writer.write(content);

            writer.close();

            System.out.println("Report Exported Successfully.");

        }

        catch (IOException e) {

            System.out.println("Error Exporting Report.");

        }

    }

}