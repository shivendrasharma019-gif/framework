package com.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * DATA-DRIVEN LAYER
 * Reads rows of test data from a JSON file and converts them into the
 * Object[][] format TestNG's @DataProvider needs.
 *
 * Each row in the JSON becomes ONE execution of the test method.
 */
public class JsonDataReader {

    public static Object[][] toDataProvider(String fileName) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File file = new File("src/test/resources/testdata/" + fileName);

            List<Map<String, String>> rows = mapper.readValue(
                    file, mapper.getTypeFactory()
                            .constructCollectionType(List.class, Map.class));

            Object[][] data = new Object[rows.size()][1];
            for (int i = 0; i < rows.size(); i++) {
                data[i][0] = rows.get(i);
            }
            return data;

        } catch (Exception e) {
            throw new RuntimeException("Could not read JSON test data: " + fileName, e);
        }
    }
}
