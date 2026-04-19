package com.omrbranch.api;

import com.omrbranch.utility.BaseClass;

import io.restassured.response.Response;

public class APIAutomation extends BaseClass {

	Object flightId;

	public void createFlight() {
		// 1. init Rest Assured
		initRestAssured();

		// 2. Add header
		addHeader("Content-Type", "application/json");

		// 3. Add the Payload
		addPayload("{\r\n" + "    \"flightName\": \"Greens\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");

		// 4. Send Request
		Response response = sendRequest("POST", "https://www.omrbranch.com/api/flights");

		// 5. Get the status Code
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		// 6. Gte the response Body
		String responseBody = getResponseBody(response);
		System.out.println(responseBody);

		Object object = response.jsonPath().get("message");
		String message = (String) object;
		System.out.println(message);

		flightId = response.jsonPath().get("data.id");
		System.out.println(flightId);

	}

	public void getSingleFlight() {
		initRestAssured();

		addHeader("Content-Type", "application/json");

		Response response = sendRequest("GET", "https://www.omrbranch.com/api/flight/" + flightId);

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		String responseBody = getResponseBody(response);
		System.out.println(responseBody);
	}

	public void updateFlightPut() {
		initRestAssured();

		addHeader("Content-Type", "application/json");

		addPayload("{\r\n" + "    \"flightName\": \"AirAsia\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 89,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_Asia\"\r\n" + "}");

		Response response = sendRequest("PUT", "https://www.omrbranch.com/api/flight/" + flightId);

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		String responseBody = getResponseBody(response);
		System.out.println(responseBody);
	}

	public void updateFlightPatch() {
		initRestAssured();

		addHeader("Content-Type", "application/json");

		addPayload("{\r\n" + "    \"Destinations\": 92\r\n" + "}");

		Response response = sendRequest("PATCH", "https://www.omrbranch.com/api/flight/" + flightId);

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		String responseBody = getResponseBody(response);
		System.out.println(responseBody);

	}

	public void getListFlights() {
		initRestAssured();

		addHeader("Content-Type", "application/json");

		Response response = sendRequest("GET", "https://www.omrbranch.com/api/flights?page=3000");

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		String responseBody = getResponseBody(response);
		System.out.println(responseBody);

	}

	public void deleteFlight() {
		initRestAssured();

		addHeader("Content-Type", "application/json");

		Response response = sendRequest("DELETE", "https://www.omrbranch.com/api/flight/" + flightId);

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		String responseBody = getResponseBody(response);
		System.out.println(responseBody);

	}

	public static void main(String[] args) {
		APIAutomation automation = new APIAutomation();
		automation.createFlight();
		automation.getSingleFlight();
		automation.getListFlights();
		automation.updateFlightPut();
		automation.updateFlightPatch();
		automation.deleteFlight();

	}
}
