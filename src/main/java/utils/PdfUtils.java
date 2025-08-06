package utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.InputStream;
import java.net.URL;

public class PdfUtils {

    public static boolean isPDFContentValidFromUrl(String pdfUrl, String expectedText) {
        try (InputStream inputStream = new URL(pdfUrl).openStream();
             PDDocument document = PDDocument.load(inputStream)) {

            String pdfText = new PDFTextStripper().getText(document);
            return pdfText.contains(expectedText);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
