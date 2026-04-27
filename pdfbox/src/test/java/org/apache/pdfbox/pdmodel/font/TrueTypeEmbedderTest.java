package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;

public class TrueTypeEmbedderTest {

    /**
     * PDFBOX-XXXX: TrueTypeEmbedder.getTag() must not throw an exception
     * when the hash code is negative.
     */
    @Test
    void testNegativeHashDoesNotCrashInRealFlow() throws Exception
    {
        try (PDDocument doc = new PDDocument())
        {
            PDPage page = new PDPage();
            doc.addPage(page);

            var fontStream = getClass().getResourceAsStream("/org/apache/pdfbox/resources/ttf/LiberationSans-Regular.ttf");

            PDType0Font font = PDType0Font.load(doc, fontStream, true);

            try (PDPageContentStream cs = new PDPageContentStream(doc, page))
            {
                cs.beginText();
                cs.setFont(font, 12);

                cs.showText("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789");

                cs.endText();
            }

            // should not throw exception
            doc.save(new ByteArrayOutputStream());
        }
    }
}