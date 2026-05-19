package com.saucedemo.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

public class JsonUtils {

    private static final Logger log = LogManager.getLogger(JsonUtils.class);
    private static final ObjectMapper mapper = new ObjectMapper();

    private JsonUtils() {}

    public static JsonNode readJsonFile(String filePath) {
        try { return mapper.readTree(new File(filePath)); }
        catch (IOException e) { throw new RuntimeException("JSON read error: " + filePath, e); }
    }

    public static <T> T readJsonAs(String filePath, Class<T> clazz) {
        try { return mapper.readValue(new File(filePath), clazz); }
        catch (IOException e) { throw new RuntimeException("JSON parse error!", e); }
    }

    public static String getJsonValue(String filePath, String key) {
        JsonNode n = readJsonFile(filePath).get(key);
        return n != null ? n.asText() : null;
    }
}
