package API;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class newapi1 {
    public static void main(String[]args)
    {
        RestAssured.baseURI="https://fakerestapi.azurewebsites.net/";
        Response res=given().log().all().headers("Content-Type","application/json").when().get("api/v1/Activities").then().log().all().assertThat().statusCode(200).extract().response();
        System.out.println(res);


    }


}
