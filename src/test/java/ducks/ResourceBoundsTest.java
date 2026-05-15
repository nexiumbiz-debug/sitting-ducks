package ducks;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class ResourceBoundsTest {

    @Test
    void keepsExistingEndpointsWorkingForReasonableInputs() {
        given().when().get("/factorial?x=5").then().statusCode(200).body(is("120"));
        given().when().get("/fibo/iterative?x=7").then().statusCode(200).body(is("21"));
        given().when().get("/fibo/recursive?x=7").then().statusCode(200).body(is("21"));
        given().when().get("/sort?x=3").then().statusCode(200).body(containsString(", "));
        given().when().get("/leak?x=3").then().statusCode(200).body(containsString(", "));
        given().when().get("/file/read?x=4").then().statusCode(200).body(containsString("["));
        given().when().get("/file/write?x=3").then().statusCode(200).body(is("0, 1, 2"));
    }

    @Test
    void rejectsInputsThatWouldMakeTheDemoPathological() {
        given().when().get("/factorial?x=1001").then().statusCode(400);
        given().when().get("/fibo/recursive?x=41").then().statusCode(400);
        given().when().get("/fibo/iterative?x=1001").then().statusCode(400);
        given().when().get("/sort?x=10001").then().statusCode(400);
        given().when().get("/leak?x=10001").then().statusCode(400);
        given().when().get("/file/read?x=8193").then().statusCode(400);
        given().when().get("/file/write?x=8193").then().statusCode(400);
        given().when().get("/sleep?x=6").then().statusCode(400);
    }
}
