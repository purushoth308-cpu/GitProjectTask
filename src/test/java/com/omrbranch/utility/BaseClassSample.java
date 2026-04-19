package com.omrbranch.utility;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClassSample {

	public void stepApiPOST(String requestBody, String requestUrl) {

		RequestSpecification reqSpec;
		// 1. Initialize the Rest Assured Class
		reqSpec = RestAssured.given();

		// 2. Pass the Header name
		reqSpec = reqSpec.header("Content-Type", "application/json");

		// 3. Pass the Authentication (optional)

		// 4. Pass the Request Body / Payload (Optional)
		reqSpec = reqSpec.body(requestBody);

		// 5. Send the Request
		Response response = reqSpec.post(requestUrl);

		// Get the status Code
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		// Get the response Body
		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

	public void apiPOST(String requestBody, String requestUrl) {

		Response response = RestAssured.given().header("Content-Type", "application/json").body(requestBody)
				.post(requestUrl);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

	public void apiGET(String Url) {

		Response response = RestAssured.given().header("Content-Type", "application/json").get(Url);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

	public void apiPATCH(String partialUpdateBody, String url) {

		Response response = RestAssured.given().header("Content-Type", "application/json").body(partialUpdateBody)
				.patch(url);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

	public void apiDELETE(String url) {

		Response response = RestAssured.given().header("Content-Type", "application/json").delete(url);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}

	public void apiPUT(String updateBody, String url) {

		Response response = RestAssured.given().header("Content-Type", "application/json").body(updateBody).put(url);

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

	}
}
