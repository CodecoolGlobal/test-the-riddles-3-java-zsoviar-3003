import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class ConfigLoader {
    public static Properties loadProperties(){
        Properties properties = new Properties();
        try {
            properties.load(Files.newInputStream(Paths.get("src/test/resources/config.properties")));
            return properties;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
