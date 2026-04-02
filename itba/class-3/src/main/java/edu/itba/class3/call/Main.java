package edu.itba.class3.call;

import edu.itba.class3.call.cost.CallCostCalculator;
import edu.itba.class3.call.cost.InternationalCallCostCalculator;
import edu.itba.class3.call.cost.LocalCallCostCalculator;
import edu.itba.class3.call.cost.NationalCallCostCalculator;

import java.util.List;

class Main {
	static void main() {
		final var factory = new CallCostCalculatorFactory(List.of(new InternationalCallCostCalculator(),
				new NationalCallCostCalculator(), new LocalCallCostCalculator(), new CallCostCalculator() {
					@Override
					public double calculateCost(Call call) {
						return 0;
					}

					@Override
					public boolean applyFor(Call call) {
						return false;
					}
				}));
	}
}