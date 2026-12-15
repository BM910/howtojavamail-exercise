package data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("emailListPU");

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
    
    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }

    static {
        Map<String, Object> properties = new HashMap<>();

        // Truyền thông tin kết nối vào JPA
        properties.put(
            "jakarta.persistence.jdbc.url",
            env("DB_URL", "jdbc:postgresql://localhost:5432/howtojdbc")
        );

        properties.put(
            "jakarta.persistence.jdbc.user",
            env("DB_USER", "postgres")
        );

        properties.put(
            "jakarta.persistence.jdbc.password",
            env("DB_PASSWORD", "123456")
        );

        properties.put(
            "jakarta.persistence.jdbc.driver",
            "org.postgresql.Driver"
        );
    }
}