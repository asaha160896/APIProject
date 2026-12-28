package API;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class postcall {
    public static void main(String[]args)
    {
        RestAssured.baseURI="https://www.google.com:";
        Response res=given().log().all().headers("Content-Type","application/json").body("\"{\\n\" +\n" +
                "                \"    \\\"username\\\" : \\\"admin\\\",\\n\" +\n" +
                "                \"    \\\"password\\\" : \\\"password123\\\"\\n\" +\n" +
                "                \"}\"").when().post("auth").then().log().all().assertThat().statusCode(200).extract().response();
        System.out.println(res);
    }
    }



