package com.compartamos.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * ConfigReader carga y expone los valores definidos en config.properties.
 * El archivo debe ubicarse en src/test/resources/config.properties.
 */
public class ConfigReader {

    private static final Logger log = LoggerFactory.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();

    static {
        loadProperties();
    }

    private ConfigReader() {
    }

    private static void loadProperties() {
        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("No se encontró 'config.properties' en el classpath. " +
                        "Asegúrate de que exista en src/test/resources/.");
            }
            properties.load(inputStream);
            log.info("config.properties cargado correctamente. Total de propiedades: {}", properties.size());

        } catch (IOException e) {
            throw new RuntimeException("Error al leer config.properties.", e);
        }
    }

    /**
     * Retorna el valor de una propiedad.
     *
     * @param key clave de la propiedad
     * @return valor de la propiedad
     * @throws RuntimeException si la clave no existe
     */
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new RuntimeException("La propiedad '" + key + "' no está definida en config.properties.");
        }
        return value.trim();
    }

    /**
     * Retorna el valor de una propiedad o un valor por defecto si no existe.
     *
     * @param key          clave de la propiedad
     * @param defaultValue valor por defecto
     * @return valor de la propiedad o defaultValue
     */
    public static String getOrDefault(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue).trim();
    }
}

