package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import models.EmployeeData;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonUtils {

    public static List<EmployeeData> readEmployeeData(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), new TypeReference<List<EmployeeData>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read employee data from JSON: " + filePath);
        }
    }
}
