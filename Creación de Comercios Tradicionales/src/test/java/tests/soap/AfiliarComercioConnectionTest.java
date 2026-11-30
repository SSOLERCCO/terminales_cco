package tests.soap;

import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import org.junit.Test;

import static interactions.soap.SendSoapRequest.SOAP_RESPONSE;
import static interactions.soap.SendSoapRequest.toAfiliarComercio;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Comprueba la conexión y la respuesta del servicio SOAP AfiliarComercio.
 */
public class AfiliarComercioConnectionTest {

    @Test
    public void shouldConnectToAfiliarComercioService() {

        Actor automation = Actor.named("Automatización");

        automation.attemptsTo(
                toAfiliarComercio()
        );

        Response response = automation.recall(SOAP_RESPONSE);

        assertNotNull(
                "El servicio SOAP no devolvió una respuesta.",
                response
        );

        assertEquals(
                "El servicio SOAP respondió con un código HTTP inesperado.",
                200,
                response.statusCode()
        );

        String responseBody = response.asString();

        assertTrue(
                "La respuesta no contiene el campo respuestaCodigo.",
                responseBody.contains("respuestaCodigo")
        );

        assertTrue(
                "La respuesta no indica que la solicitud fue procesada correctamente.",
                responseBody.contains("true")
        );

        assertTrue(
                "La respuesta no contiene la descripción esperada.",
                responseBody.contains("La solicitud será procesada en batch")
        );
    }
}