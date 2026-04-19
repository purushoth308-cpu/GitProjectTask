package com.omrbranch.postmanbasicauthlogin;

import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.utility.BaseClass;

import io.restassured.response.Response;

public class Login extends BaseClass {
	String logtoken;

	public String postmanBasicAuthLogin() {
		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("purushoth308@gmail.com", "Omrbranch@123");
		Response response = sendRequest("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		getResponseBody(response);

		// Retrive
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);

		logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		return logtoken;
	}

	public static void main(String[] args) {
		Login login = new Login();
		login.postmanBasicAuthLogin();
	}

}
