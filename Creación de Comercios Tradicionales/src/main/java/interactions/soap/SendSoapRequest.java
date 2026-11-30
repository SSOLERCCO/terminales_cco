package interactions.soap;

import config.EnvironmentConfig;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import utils.soap.SoapRequestBuilder;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Envía la solicitud de afiliación al servicio SOAP.
 */
public class SendSoapRequest implements Interaction {

    private static final int TIMEOUT_MILLISECONDS = 15_000;

    public static final String SOAP_RESPONSE =
            "SOAP_AFILIAR_COMERCIO_RESPONSE";

    public static SendSoapRequest toAfiliarComercio() {
        return instrumented(SendSoapRequest.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String serviceUrl =
                EnvironmentConfig.get("SOAP_AFILIAR_COMERCIO_URL");

        String soapAction =
                EnvironmentConfig.get("SOAP_AFILIAR_COMERCIO_ACTION");

        boolean ignoreHttpsErrors = Boolean.parseBoolean(
                EnvironmentConfig.get("SOAP_IGNORE_HTTPS_ERRORS")
        );

        String requestBody = SoapRequestBuilder.build();

        RestAssuredConfig timeoutConfig = RestAssuredConfig.config()
                .httpClient(
                        HttpClientConfig.httpClientConfig()
                                .setParam(
                                        "http.connection.timeout",
                                        TIMEOUT_MILLISECONDS
                                )
                                .setParam(
                                        "http.socket.timeout",
                                        TIMEOUT_MILLISECONDS
                                )
                                .setParam(
                                        "http.connection-manager.timeout",
                                        (long) TIMEOUT_MILLISECONDS
                                )
                );

        RequestSpecification request = SerenityRest.given()
                .config(timeoutConfig)
                .contentType("text/xml; charset=UTF-8")
                .header("SOAPAction", soapAction)
                .body(requestBody);

        if (ignoreHttpsErrors) {
            request.relaxedHTTPSValidation();
        }

        Response response = request.post(serviceUrl);

        actor.remember(SOAP_RESPONSE, response);
    }
}