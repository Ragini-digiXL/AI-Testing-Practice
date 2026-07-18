package com.restfulbooker;

import com.restfulbooker.models.AuthRequest;
import com.restfulbooker.models.BookingDates;
import com.restfulbooker.models.BookingRequest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingTests extends BaseTest {

    @Test
    public void testCreateBooking() {
        BookingRequest request = new BookingRequest(
                "Jim", "Brown", 111,
                true,
                new BookingDates("2018-01-01", "2019-01-01"),
                "Breakfast"
        );

        Response response = given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .response();

        Assert.assertNotNull(response.jsonPath().getInt("bookingid"));
        Assert.assertEquals(response.jsonPath().getString("booking.firstname"), "Jim");
    }

    @Test
    public void testGetBookingIds() {
        given()
                .accept(ContentType.JSON)
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetSingleBooking() {
        int bookingId = createBookingAndReturnId();

        given()
                .accept(ContentType.JSON)
                .when()
                .get("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", org.hamcrest.Matchers.equalTo("Jim"));
    }

    @Test
    public void testAuthToken() {
        AuthRequest authRequest = new AuthRequest("admin", "password123");

        given()
                .contentType(ContentType.JSON)
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .body("token", org.hamcrest.Matchers.notNullValue());
    }

    @Test
    public void testUpdateBooking() {
        int bookingId = createBookingAndReturnId();

        BookingRequest updated = new BookingRequest(
                "James", "Brown", 222,
                false,
                new BookingDates("2020-01-01", "2021-01-01"),
                "Lunch"
        );

        String token = getAuthToken();

        given()
                .contentType(ContentType.JSON)
                .cookie("token", token)
                .body(updated)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", org.hamcrest.Matchers.equalTo("James"));
    }

    @Test
    public void testPartialUpdateBooking() {
        int bookingId = createBookingAndReturnId();

        Map<String, Object> partial = new HashMap<>();
        partial.put("firstname", "Janet");

        String token = getAuthToken();

        given()
                .contentType(ContentType.JSON)
                .cookie("token", token)
                .body(partial)
                .when()
                .patch("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", org.hamcrest.Matchers.equalTo("Janet"));
    }

    @Test
    public void testDeleteBooking() {
        int bookingId = createBookingAndReturnId();

        String token = getAuthToken();

        given()
                .cookie("token", token)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);
    }

    @Test
    public void testPingEndpoint() {
        given()
                .when()
                .get("/ping")
                .then()
                .statusCode(201);
    }

    private int createBookingAndReturnId() {
        BookingRequest request = new BookingRequest(
                "Jim", "Brown", 111,
                true,
                new BookingDates("2018-01-01", "2019-01-01"),
                "Breakfast"
        );

        Response response = given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.jsonPath().getInt("bookingid");
    }

    private String getAuthToken() {
        AuthRequest authRequest = new AuthRequest("admin", "password123");

        Response response = given()
                .contentType(ContentType.JSON)
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.jsonPath().getString("token");
    }
}
