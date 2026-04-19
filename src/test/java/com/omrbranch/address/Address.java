package com.omrbranch.address;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.citylist.CityList_Input_Pojo;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Input_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Output_Pojo;
import com.omrbranch.pojo.statelist.Datum;
import com.omrbranch.pojo.statelist.StateList_Output_pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Output_Pojo;
import com.omrbranch.postmanbasicauthlogin.Login;
import com.omrbranch.utility.BaseClass;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Address extends BaseClass {
	String stateIdText;
	String logtoken;
	int stateId;
	int cityId;
	String addressId;

	public void stateList() {
		initRestAssured();
		addHeader("accept", "application/json");
		Response response = sendRequest("GET", "https://omrbranch.com/api/stateList");

		int statusCode = response.getStatusCode();
		System.out.println(statusCode);

		StateList_Output_pojo stateList_Output_pojo = response.as(StateList_Output_pojo.class);
		ArrayList<Datum> stateList = stateList_Output_pojo.getData();

		for (Datum eachStateList : stateList) {
			String stateName = eachStateList.getName();
			if (stateName.equals("Tamil Nadu")) {
				stateId = eachStateList.getId();
				stateIdText = String.valueOf(stateId);
				System.out.println("Tamil Nadu StateId : " + stateId);
				break;
			}
		}
	}

	public void cityList() {
		// 1. init Rest Assured
		initRestAssured();

		// 2. Add Headers
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		// 3. Payload
		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(stateIdText);
		addPayload(cityList_Input_Pojo);

		// 4. Send Req
		Response response = sendRequest("POST", "https://omrbranch.com/api/cityList");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);

		// Find the city id of Yercaud
		ArrayList<com.omrbranch.pojo.citylist.Datum> data = cityList_Output_Pojo.getData();

		for (com.omrbranch.pojo.citylist.Datum eachCityList : data) {
			String cityName = eachCityList.getName();

			if (cityName.equals("Chennai")) {
				cityId = eachCityList.getId();
				System.out.println("Chennai City Id : " + cityId);
				break;
			}
		}
	}

	public void addUserAddress() {
		initRestAssured();

		Login login = new Login();
		logtoken = login.postmanBasicAuthLogin();
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		AddUserAddress_Input_Pojo address_Input_Pojo = new AddUserAddress_Input_Pojo("Purushothaman", "J", "9994736364",
				"appartment", stateId, cityId, 101, "635119", "5/67 ezhil nagar", "Home");
		addPayload(address_Input_Pojo);
		Response response = sendRequest("POST", "https://omrbranch.com/api/addUserAddress");
		int statusCode = response.getStatusCode();
		System.out.println("Add User Address Statuscode : " + statusCode);
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);

		System.out.println(addUserAddress_Output_Pojo.getMessage());
		int address_id = addUserAddress_Output_Pojo.getAddress_id();
		addressId = String.valueOf(address_id);
		System.out.println("Address Id : " + address_id);
		System.out.println(addUserAddress_Output_Pojo.getStatus());
	}

	public void updateUserAddress() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(addressId, "Deva",
				"G", "9994736364", "Tirupattur", stateId, cityId, 101, "635602", "10,Thendral Nagar", "home");
		addPayload(updateUserAddress_Input_Pojo);

		Response response = sendRequest("PUT", "https://omrbranch.com/api/updateUserAddress");
		int statusCode = response.getStatusCode();
		System.out.println("Update User Address Statuscode : " + statusCode);

		UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(UpdateUserAddress_Output_Pojo.class);
		String updateaddress = updateUserAddress_Output_Pojo.getMessage();
		System.out.println(updateaddress);

	}

	public void getUserAddress() {
		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		Response response = sendRequest("GET", "https://omrbranch.com/api/getUserAddress");
		String responseBody = getResponseBody(response);
		System.out.println(responseBody);
	}

	public void deleteAddress() {

		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + logtoken);
		Header h3 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(addressId);
		addPayload(deleteAddress_Input_Pojo);

		Response response = sendRequest("DELETE", "https://omrbranch.com/api/deleteAddress");
		int statusCode = response.getStatusCode();
		System.out.println("Address Deleted Statuscode : " + statusCode);

		DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);
		String addressDeleteMsg = deleteAddress_Output_Pojo.getMessage();
		System.out.println(addressDeleteMsg);

	}

	public static void main(String[] args) {
		Address address = new Address();
		address.stateList();
		address.cityList();
		address.addUserAddress();
		address.updateUserAddress();
		address.getUserAddress();
		address.deleteAddress();

	}

}
