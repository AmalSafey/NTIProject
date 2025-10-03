package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.ReportData;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonReader {

    public static List<ReportData> readReportData(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(
                    new File(filePath),
                    new TypeReference<List<ReportData>>() {}
            );
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading JSON file: " + filePath);
        }
    }
}
