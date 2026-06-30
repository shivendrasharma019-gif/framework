package com.framework.keywords;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * KEYWORD-DRIVEN LAYER
 * Reads keywords.json and returns the list of TestStep objects for a
 * given test name (e.g. "LoginTest" -> list of its steps).
 */
public class KeywordReader {

    public static List<TestStep> getSteps(String testName) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            File file = new File("src/test/resources/testdata/keywords.json");

            Map<String, List<TestStep>> allSteps = mapper.readValue(
                    file, mapper.getTypeFactory()
                            .constructMapType(Map.class, String.class, List.class));

            // Re-read with proper generic typing for the specific test
            Map<String, Object> raw = mapper.readValue(file, Map.class);
            List<Map<String, Object>> rawSteps = (List<Map<String, Object>>) raw.get(testName);

            List<TestStep> steps = mapper.convertValue(
                    rawSteps,
                    mapper.getTypeFactory().constructCollectionType(List.class, TestStep.class));

            return steps;

        } catch (Exception e) {
            throw new RuntimeException("Could not read keywords.json for: " + testName, e);
        }
    }
}
