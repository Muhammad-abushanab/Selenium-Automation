package Utilites;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyManager {
    private static PropertyManager instance;
    private String url;
    private static final String path = "src/test/java/Utilites/config.properties";

    private PropertyManager() {
        System.out.println("Created the instance");
        loadData();
    }

    public static synchronized PropertyManager getInstance() {
        if (instance == null) {
            instance = new PropertyManager();
        }
        return instance;
    }

    private void loadData() {
        Properties config = new Properties();
        try (FileInputStream file = new FileInputStream(path)) {
            config.load(file);
            url = config.getProperty("URL");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getUrl() {
        return url;
    }
}
