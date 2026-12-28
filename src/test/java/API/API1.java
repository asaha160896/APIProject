package API;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class API1 {
    public static void main(String[] args)
    {
        RestAssured.baseURI="https://restful-booker.herokuapp.com/";
        Response res = given().log().all().headers("Content-Type","application/json").body("{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}").when().post("auth").then().log().all().assertThat().statusCode(200).extract().response();

        System.out.println(res);
    }



}
