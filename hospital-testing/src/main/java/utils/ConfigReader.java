package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_FILE_NAME = "config.properties";

    // hàm load file properties (tự động gọi khi cần)
    private static void loadProperties() {
        if (properties != null) return; // ✅ đúng

        properties = new Properties();
        try {
            InputStream inputStream =
                    ConfigReader.class
                            .getClassLoader()
                            .getResourceAsStream(CONFIG_FILE_NAME);

            if (inputStream == null) {
                throw new RuntimeException("Không tìm thấy config.properties");
            }

            properties.load(inputStream);
            inputStream.close();

        } catch (Exception e) {
            throw new RuntimeException("Lỗi load config.properties", e);
        }
    }


    // Hàm lấy giá trị từ properties theo key
    public static String getProperty(String key) {
        // nếu properties chưa dc load thì load trước
        if (properties == null) loadProperties();
        return properties.getProperty(key);
    }

    // Hàm lấy giá trị với giá trị mặc định nếu khộng tìm thấy
    public static String getProperty(String key, String defaultValue) {
    // Nếu properties chưa dc load thì load trước
        if (properties == null) loadProperties();
        return properties.getProperty(key, defaultValue);
    }

    // viết hàm lấy thông tin từ config.properties
    public static String getAdminUsername() {
        return getProperty("valid.username", "Admin");
    }
    public static String getAdminPassword() {
        return getProperty("valid.password", "test");
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    public static String getReportPath(){
        return properties.getProperty("report.path");
    }

    public static String getLoginUrl(){
        return properties.getProperty("login.url");
    }
}
