package edu.itba.class3.call;

import edu.itba.class3.call.cost.CallCostCalculator;
import edu.itba.class3.call.exception.CallCostCalculatorNotFound;
import lombok.RequiredArgsConstructor;

import java.util.Collection;

@RequiredArgsConstructor
public class CallCostCalculatorFactory {

	private final Collection<CallCostCalculator> costCalculators;

	CallCostCalculator create(Call call) {
		return this.costCalculators.stream().filter(callCostCalculator -> callCostCalculator.applyFor(call)).findFirst()
				.orElseThrow(() -> new CallCostCalculatorNotFound());
	}
}
