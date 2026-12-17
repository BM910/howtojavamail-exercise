
package data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class DBUtil {

    private static final EntityManagerFactory emf = createEntityManagerFactory();

    private static EntityManagerFactory createEntityManagerFactory() {

        Map<String, Object> properties = new HashMap<>();

        // Database URL
        properties.put(
            "jakarta.persistence.jdbc.url",
            env("DB_URL", "jdbc:postgresql://localhost:5432/howtojpa")
        );

        // Database username
        properties.put(
            "jakarta.persistence.jdbc.user",
            env("DB_USER", "postgres")
        );

        // Database password
        properties.put(
            "jakarta.persistence.jdbc.password",
            env("DB_PASSWORD", "123456")
        );

        // JDBC Driver
        properties.put(
            "jakarta.persistence.jdbc.driver",
            "org.postgresql.Driver"
        );

        return Persistence.createEntityManagerFactory(
            "emailListPU",
            properties
        );
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);

        return value != null && !value.isBlank()
                ? value
                : defaultValue;
    }
}
