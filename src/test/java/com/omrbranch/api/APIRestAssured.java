package com.omrbranch.api;

import com.omrbranch.utility.BaseClassSample;

public class APIRestAssured extends BaseClassSample {
	public void createFlight() {
		apiPOST("{\r\n" + "    \"flightName\": \"FlyEmirates\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}",
				"https://www.omrbranch.com/api/flights");

	}

	public void searchFlight() {
		apiGET("https://www.omrbranch.com/api/flight/64561");

	}

	public void searchFlightList() {
		apiGET("https://www.omrbranch.com/api/flights?page=1");

	}

	public void updateFlight() {
		apiPUT("{\r\n" + "    \"flightName\": \"AirAsia\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": 89,\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}",
				"https://www.omrbranch.com/api/flight/64561");

	}

	public void partialUpdateFlight() {
		apiPATCH("{\r\n" + "    \"Destinations\": 92\r\n" + "}", "https://www.omrbranch.com/api/flight/64561");

	}

	public void deleteFlight() {
		apiDELETE("https://www.omrbranch.com/api/flight/64561");
		System.out.println("Flight Entry Deleted Successfully");

	}

	public static void main(String[] args) {

		APIRestAssured apiRestAssured = new APIRestAssured();
		apiRestAssured.createFlight();
		apiRestAssured.searchFlight();
		apiRestAssured.searchFlightList();
		apiRestAssured.updateFlight();
		apiRestAssured.partialUpdateFlight();
		apiRestAssured.deleteFlight();

	}

}
