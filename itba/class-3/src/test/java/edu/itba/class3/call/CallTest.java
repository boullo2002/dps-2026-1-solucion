package edu.itba.class3.call;

import edu.itba.class3.call.cost.InternationalCallCostCalculator;
import edu.itba.class3.call.cost.LocalCallCostCalculator;
import edu.itba.class3.call.cost.NationalCallCostCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class CallTest {
	private Call localCall;
	private Call nationalCall;
	private Call internationalCall;

	@BeforeEach
	void setUp() {
		final var originNumber = PhoneNumber.builder().areaCode(351).countryCode(54).number(32323232).build();
		final var destinationNumber = PhoneNumber.builder().areaCode(351).countryCode(54).number(32323232).build();
		final var internationalDestinationNumber = PhoneNumber.builder().areaCode(351).countryCode(55).number(32323232)
				.build();
		final var nationalDestinationNumber = PhoneNumber.builder().areaCode(11).countryCode(54).number(32323232)
				.build();
		final var costCalculatorFactory = new CallCostCalculatorFactory(List.of(new LocalCallCostCalculator(),
				new NationalCallCostCalculator(), new InternationalCallCostCalculator()));
		this.localCall = new Call(originNumber, destinationNumber, 300, costCalculatorFactory);
		this.nationalCall = new Call(originNumber, nationalDestinationNumber, 300, costCalculatorFactory);
		this.internationalCall = new Call(originNumber, internationalDestinationNumber, 300, costCalculatorFactory);
	}

	@Test
	void calculateCostOfLocalCall() {
		final double localCost = this.localCall.calculateCost();
		assertThat(localCost, is(60.0));
	}

	@Test
	void calculateCostOfNationalCall() {
		final double nationalCost = this.nationalCall.calculateCost();
		assertThat(nationalCost, is(150.0));
	}

	@Test
	void calculateCostOfInternationalCall() {
		final double internationalCost = this.internationalCall.calculateCost();
		assertThat(internationalCost, is(300.0));
	}

	@Test
	void isLocalReturnsTrueWhenCallIsLocal() {
		assertThat(this.localCall.isLocal(), is(true));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsNational() {
		assertThat(this.nationalCall.isLocal(), is(false));
	}

	@Test
	void isLocalReturnsFalseWhenCallIsInternational() {
		assertThat(this.internationalCall.isLocal(), is(false));
	}

	@Test
	void isNationalReturnsTrueWhenCallIsNational() {
		assertThat(this.nationalCall.isNational(), is(true));
	}

	@Test
	void isInternationalReturnsTrueWhenCallIsInternational() {
		assertThat(this.internationalCall.isInternational(), is(true));
	}
}
