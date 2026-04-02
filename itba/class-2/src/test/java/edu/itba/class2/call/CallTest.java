package edu.itba.class2.call;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class CallTest {
	private Call localCall;
	private Call nationalCall;
	private Call internationalCall;

	@BeforeEach
	void setUp() {
		this.localCall = new LocalCall(54, 11, 388477183, 54, 11, 373213, 300);
		this.nationalCall = new NationalCall(54, 11, 388477183, 54, 32344, 4833213, 500);
		this.internationalCall = new InternationalCall(54, 11, 388477183, 323, 594, 8232653, 1030);
	}

	@Test
	public void calculateCostOfLocalCall() {
		final double localCost = this.localCall.calculateCost();
		assertThat(localCost, is(0.2));
	}

	@Test
	public void calculateCostOfNationalCall() {
		final double nationalCost = this.nationalCall.calculateCost();
		assertThat(nationalCost, is(0.5));
	}

	@Test
	public void calculateCostOfInternationalCall() {
		final double internationalCost = this.internationalCall.calculateCost();
		assertThat(internationalCost, is(1.0));
	}

	@Test
	public void isLocalReturnsTrueWhenCallIsLocal() {
		assertThat(this.localCall.isLocal(), is(true));
	}

	@Test
	public void isLocalReturnsFalseWhenCallIsNational() {
		assertThat(this.nationalCall.isLocal(), is(false));
	}

	@Test
	public void isLocalReturnsFalseWhenCallIsInternational() {
		assertThat(this.internationalCall.isLocal(), is(false));
	}

	@Test
	public void isNationalReturnsTrueWhenCallIsNational() {
		assertThat(this.nationalCall.isNational(), is(true));
	}

	@Test
	public void isInternationalReturnsTrueWhenCallIsInternational() {
		assertThat(this.internationalCall.isInternational(), is(true));
	}
}
