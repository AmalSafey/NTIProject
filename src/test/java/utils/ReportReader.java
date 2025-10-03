package utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.File;
import java.io.IOException;

public class ReportReader {

    public String readPdfContent(String filePath) throws IOException {
        PDDocument document = null;
        try {
            document = PDDocument.load(new File(filePath));
            PDFTextStripper pdfStripper = new PDFTextStripper();
            return pdfStripper.getText(document);
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }


    public String waitForFileDownload(String directoryPath, String fileNameStartsWith, int timeoutInSeconds) {
        File dir = new File(directoryPath);
        long endTime = System.currentTimeMillis() + (timeoutInSeconds * 1000L);

        while (System.currentTimeMillis() < endTime) {
            File[] files = dir.listFiles((d, name) -> name.startsWith(fileNameStartsWith));
            if (files != null && files.length > 0) {
                return files[0].getAbsolutePath();
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        return null;
    }
}