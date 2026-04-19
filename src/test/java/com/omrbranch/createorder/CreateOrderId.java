package com.omrbranch.createorder;

import java.util.ArrayList;
import java.util.List;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Input_Pojo;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Output_Pojo;
import com.omrbranch.pojo.getsearchresult.Variation;
import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasicAuthLogin_Output_Pojo;
import com.omrbranch.pojo.searchproduct.Datum;
import com.omrbranch.pojo.searchproduct.SearchProduct_Input_pojo;
import com.omrbranch.pojo.searchproduct.SearchProduct_Output_pojo;
import com.omrbranch.utility.BaseClass;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class CreateOrderId extends BaseClass {
	String logtoken;
	String productIdTxt;
	String catogeryIdTxt;
	String type;

	public void postmanBasicAuthLogin() {
		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("purushoth308@gmail.com", "Omrbranch@123");
		Response response = sendRequest("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");

		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
				.as(PostmanBasicAuthLogin_Output_Pojo.class);

		logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();

	}

	public void searchProduct() {

		initRestAssured();

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");

		lstHeader.add(h1);
		lstHeader.add(h2);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

		SearchProduct_Input_pojo searchProduct_Input_pojo = new SearchProduct_Input_pojo("Nuts");
		addPayload(searchProduct_Input_pojo);

		Response response = sendRequest("POST", "https://omrbranch.com/api/searchProduct");
		int statusCode = getStatusCode(response);
		System.out.println(statusCode);

		SearchProduct_Output_pojo searchProduct_Output_pojo = response.as(SearchProduct_Output_pojo.class);
		ArrayList<Datum> data = searchProduct_Output_pojo.getData();
		for (Datum eachProduct : data) {

			if (eachProduct.getText().equals("Amazon Brand - Vedaka Popular Whole Almonds in Fruit & Nuts")) {
				int productId = eachProduct.getId();
				productIdTxt = String.valueOf(productId);
				int category_id = eachProduct.getCategory_id();
				catogeryIdTxt = String.valueOf(category_id);
				System.out.println(productId);
				System.out.println(category_id);
				type = eachProduct.getType();
				break;
			}

		}

	}

	public void getSearchResult() {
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

		GetSearchResult_Input_Pojo getSearchResult_Input_Pojo = new GetSearchResult_Input_Pojo(catogeryIdTxt,
				productIdTxt, type);
		addPayload(getSearchResult_Input_Pojo);

		Response response = sendRequest("POST", "https://omrbranch.com/api/getSearchResult");
		GetSearchResult_Output_Pojo getSearchResult_Output_pojo = response.as(GetSearchResult_Output_Pojo.class);
		ArrayList<com.omrbranch.pojo.getsearchresult.Datum> data = getSearchResult_Output_pojo.getData();
		for (com.omrbranch.pojo.getsearchresult.Datum eachVarient : data) {

			ArrayList<Variation> variations = eachVarient.getVariations();
			for (Variation varient : variations) {
				String specifications = varient.getSpecifications();
				if (specifications.equals("500 g")) {
					int varientId = varient.getId();
					System.out.println(varientId);
					break;
				}
			}
		}
	}

	public static void main(String[] args) {
		CreateOrderId createOrderId = new CreateOrderId();
		createOrderId.postmanBasicAuthLogin();
		createOrderId.searchProduct();
		createOrderId.getSearchResult();

	}

}
