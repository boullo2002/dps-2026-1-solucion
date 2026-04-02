import edu.itba.class3.exchange.CurrencyApiProvider;
import edu.itba.class3.exchange.CurrencyConverter;
import edu.itba.class3.exchange.UnirestHttpClient;

void main() {
	final var httpClient = new UnirestHttpClient();
	final var provider = new CurrencyApiProvider(httpClient);
	final var converter = new CurrencyConverter(provider);
	System.out.println(converter.convert(Currency.getInstance("EUR"), Currency.getInstance("USD"), 100));
}
