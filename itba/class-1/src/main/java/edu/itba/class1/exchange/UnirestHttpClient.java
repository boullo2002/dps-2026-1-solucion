package edu.itba.class1.exchange;

import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.JsonNode;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import edu.itba.class1.exchange.http.HttpClient;

import java.net.URI;
import java.util.Map;

public class UnirestHttpClient implements HttpClient {

	HttpResponse<JsonNode> callWith(final String url, final String baseCurrency, final String targetCurrency) {
		// Query the API using API Key, base currency and target currency.
		final HttpResponse<JsonNode> response;
		try {
			response = Unirest.get(url).queryString("base_currency", baseCurrency)
					.queryString("currencies", targetCurrency).header("accept", "application/json")
					.header("apikey", "fca_live_tMQ4oYRmk8T587mrTdOFbTREYXjqCLRkXwJUS4C6").asJson();
		} catch (final UnirestException e) {
			System.err.println("Error: " + e.getMessage());
			return null;
		}

		// Check if the response is successful (status code 200).
		if (response.getStatus() != 200) {
			System.err.println("Error: " + response.getStatus());
		}

		return response;
	}

	@Override
	public edu.itba.class1.exchange.http.HttpResponse get(URI url, Map<String, Object> queryParams,
			Map<String, String> headers) {
		try {
			final var response = Unirest.get(url.toString()).queryString(queryParams).headers(headers).asString();
			return new edu.itba.class1.exchange.http.HttpResponse(response.getBody(), response.getStatus());
		} catch (final Exception e) {
			System.err.println("Error: " + e.getMessage());
			return new edu.itba.class1.exchange.http.HttpResponse("Internal Server Error", 500);
		}
	}
}
