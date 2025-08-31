package org.config;

import org.yaml.snakeyaml.Yaml;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Map;

public class YamlReader {

    public static Map<String, Object> readYamlFromPath(String filePath) {
        Yaml yaml = new Yaml();
        try {
            InputStream inputStream = new FileInputStream(filePath);
            return yaml.load(inputStream);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("YAML file not found at: " + filePath, e);
        }
    }

    public static void main(String[] args) {
        String path = "src/test/resources/config.yml";
        Map<String, Object> data = readYamlFromPath(path);  // 🔹 File must be in src/test/resources
        System.out.println(data);
    }
}
