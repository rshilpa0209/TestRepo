package utils;

import org.config.YamlReader;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class YAMLReader {
    public static Map<String, Object> getData(String filePath) {
        Yaml yaml = new Yaml();
        InputStream inputStream = YamlReader.class.getClassLoader().getResourceAsStream(filePath);
        if (inputStream == null) {
            throw new RuntimeException("YAML file not found: " + filePath);
        }
        return yaml.load(inputStream);
    }
}
