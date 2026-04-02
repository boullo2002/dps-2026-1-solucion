package edu.itba.class3.call.cost;

import edu.itba.class3.call.Call;

public interface CallCostCalculator {

	double calculateCost(Call call);

	boolean applyFor(Call call);

}
