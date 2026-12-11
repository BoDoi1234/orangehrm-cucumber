package orangehrm.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class FileUtil {
    public Properties readPropertiesFile(String filePath) {
        Properties properties = new Properties();

        try {
            InputStream inputStream = new FileInputStream(filePath);
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            properties.load(inputStreamReader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return properties;
    }

    public JsonNode readJsonFile(String filePath) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode rootNode = objectMapper.readTree(new File(filePath));
            return rootNode;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Workbook readExcelFile(String filePath) {
        Workbook workbook;
        try {
            workbook = WorkbookFactory.create(new FileInputStream(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return workbook;
    }

    public String readPdfFileContent(String filePath) {
        try {
            PDDocument document = Loader.loadPDF(new File(filePath));
            return new PDFTextStripper().getText(document);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
