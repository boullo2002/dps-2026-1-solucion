package edu.itba.class3.call.cost;

import edu.itba.class3.call.Call;

public class InternationalCallCostCalculator implements CallCostCalculator {

	@Override
	public double calculateCost(Call call) {
		return 1.0 * call.getDurationInSeconds();
	}

	@Override
	public boolean applyFor(Call call) {
		return call.isInternational();
	}
}
