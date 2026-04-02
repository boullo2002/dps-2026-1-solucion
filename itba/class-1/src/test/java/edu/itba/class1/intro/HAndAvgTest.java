package edu.itba.class1.intro;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

class HAndAvgTest {

	@Test
	void testAAndHWithPositiveNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {1, 2, 3, 4, 5};

		// When
		final var result = handAvg.aAndH(input);

		// Then
		assertThat(result, is("A&H:3.0,5.0"));
	}

	@Test
	void testAAndHWithNegativeNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {-1, -2, -3, -4, -5};

		// When
		final var result = handAvg.aAndH(input);

		// Then
		assertThat(result, is("A&H:-3.0,-1.0"));
	}

	@Test
	void testAAndHWithMixedNumbers() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {-1, 2, -3, 4, -5};

		// When
		final var result = handAvg.aAndH(input);

		// Then
		assertThat(result, is("A&H:-0.6,4.0"));
	}

	@Test
	void testAAndHWithSingleNumber() {
		// Given
		final var handAvg = new HAndAvg();
		final int[] input = {42};

		// When
		final var result = handAvg.aAndH(input);

		// Then
		assertThat(result, is("A&H:42.0,42.0"));
	}
}
