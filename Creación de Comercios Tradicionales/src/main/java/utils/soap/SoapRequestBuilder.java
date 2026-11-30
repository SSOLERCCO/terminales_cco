package utils.soap;

import config.EnvironmentConfig;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Lee y prepara la plantilla XML de la solicitud SOAP.
 */
public final class SoapRequestBuilder {

    private static final String TEMPLATE_PATH =
            "bodies/soap/afiliar-comercio-request.xml";

    private SoapRequestBuilder() {
    }

    public static String build() {
        String template = readTemplate();

        String currentDate = OffsetDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ"));

        String uniqueCode = String.format(
                "%08d",
                java.time.Instant.now().getEpochSecond() % 100_000_000L
        );

        String comercioIdentificacion = "9" + uniqueCode + "1";
        String bancoCuenta = "11" + uniqueCode;
        String representanteIdentificacion = "52" + uniqueCode;

        String requestBody = template
                .replace("${SOLICITUD_RADICADO}", uniqueCode)
                .replace("${COMERCIO_CODIGO_UNICO}", uniqueCode)
                .replace("${COMERCIO_IDENTIFICACION}", comercioIdentificacion)
                .replace("${BANCO_CUENTA}", bancoCuenta)
                .replace("${REPRESENTANTE_IDENTIFICACION}", representanteIdentificacion)
                .replace("${SOLICITUD_FECHA_REGISTRO_CU}", currentDate)
                .replace(
                        "${SOAP_AFILIAR_COMERCIO_USUARIO}",
                        EnvironmentConfig.get("SOAP_AFILIAR_COMERCIO_USUARIO")
                )
                .replace(
                        "${SOAP_AFILIAR_COMERCIO_TOKEN}",
                        EnvironmentConfig.get("SOAP_AFILIAR_COMERCIO_TOKEN")
                );

        if (requestBody.contains("${")) {
            throw new IllegalStateException(
                    "La solicitud SOAP contiene variables pendientes por reemplazar."
            );
        }

        return requestBody;
    }
    private static String readTemplate() {
        try (InputStream inputStream =
                     SoapRequestBuilder.class.getClassLoader()
                             .getResourceAsStream(TEMPLATE_PATH)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "No se encontró la plantilla SOAP: " + TEMPLATE_PATH
                );
            }

            return new String(
                    inputStream.readAllBytes(),
                    StandardCharsets.UTF_8
            );

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "No fue posible leer la plantilla SOAP.",
                    exception
            );
        }
    }
}