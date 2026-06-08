import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class ApiAutomationTest {

    @BeforeAll
    public static void setup() {
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void test_GetKullanicilariListele() {
        given()
                .header("User-Agent", "Mozilla/5.0")
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .time(Matchers.lessThan(5000L));
    }

    @Test
    public void test_PostYeniKullaniciOlustur() {
        String jsonBody = "{\"title\": \"Eyup\", \"body\": \"QA Test\", \"userId\": 1}";

        given()
                .header("User-Agent", "Mozilla/5.0")
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Eyup"))
                .body("id", notNullValue())
                .time(Matchers.lessThan(5000L));
    }
}