package edu.itba.class1.exchange;

import com.mashape.unirest.http.JsonNode;
import edu.itba.class1.exchange.http.HttpResponse;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CurrencyConverterTest {

	@Test
	void testConvert() {
		// Given
		final var apiRequest = mock(UnirestHttpClient.class);
		@SuppressWarnings("unchecked")
		final var mock = mock(HttpResponse.class);

		when(apiRequest.get(any(), any(), any())).thenReturn(mock);
		when(mock.statusCode()).thenReturn(200);
		when(mock.body()).thenReturn(new JsonNode("{\"data\":{\"USD\":1.05}}").toString());

		final var converter = new CurrencyConverter(apiRequest);

		// When
		final var result = converter.convert("EUR", "USD", 100);

		// Then
		assertThat(result, closeTo(105, 0.01));
	}
}