package edu.itba.class1.intro;

import java.util.Arrays;

public class HAndAvg {

	public String aAndH(int[] values) {
		final var average = this.calculateAverage(values);
		final var highest = this.findHighest(values);

		return this.formatResult(average, highest);
	}

	private double calculateAverage(int[] values) {
		return Arrays.stream(values).asDoubleStream().average().orElse(0.0);
	}

	private double findHighest(int[] values) {
		return Arrays.stream(values).max().orElse(Integer.MIN_VALUE);
	}

	private String formatResult(double average, double highest) {
		return String.format("A&H:%s,%s", average, highest);
	}
}
