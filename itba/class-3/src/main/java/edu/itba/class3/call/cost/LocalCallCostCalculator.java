package edu.itba.class3.call.cost;

import edu.itba.class3.call.Call;

public class LocalCallCostCalculator implements CallCostCalculator {

	@Override
	public double calculateCost(Call call) {
		return 0.2 * call.getDurationInSeconds();
	}

	@Override
	public boolean applyFor(Call call) {
		return call.isLocal();
	}
}
