package utils;

import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

public class CustomLogger {

    public static RequestSpecification logRequest(RequestSpecification request) {

        return request
                .log().method()
                .log().uri()
                .log().headers()
                .log().body();
    }

    public static void logResponse() {

        System.out.println("Response logged successfully");
    }
}