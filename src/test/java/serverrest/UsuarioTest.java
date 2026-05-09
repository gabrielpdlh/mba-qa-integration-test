package serverrest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UsuarioTest {
    private String usuarioId;

    @BeforeAll
    public static void setupTest(){
        RestAssured.baseURI = "https://serverest.dev";
    }

    @BeforeEach
    void createUser(){
        UsuarioReqDTO usuarioReqDTO = new UsuarioReqDTO();

        usuarioId = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(usuarioReqDTO.getUsuarioPreenchido())
                .when()
                .post("/usuarios")
                .then()
                .statusCode(HttpStatus.SC_CREATED)
                .extract()
                .path("_id");
    }

    @Test
    void buscarUsuarioPorId() {
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .pathParam("id", usuarioId)
                .when()
                .get("/usuarios/{id}")
                .then()
                .statusCode(HttpStatus.SC_OK);
    }


}
