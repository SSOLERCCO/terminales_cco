package config;

import io.github.cdimascio.dotenv.Dotenv;

/** Administra las variables de configuración del proyecto almacenadas en el archivo .env. */
public final class EnvironmentConfig {
    private static final Dotenv DOTENV = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private EnvironmentConfig() {
        // Evita que esta clase sea instanciada.
    }
    /** Obtiene el valor de una variable configurada en el archivo .env.*/
    public static String get(String variableName) {
        String value = DOTENV.get(variableName);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "La variable obligatoria '" + variableName
                            + "' no está configurada en el archivo .env."
            );
        }

        return value;
    }
}


