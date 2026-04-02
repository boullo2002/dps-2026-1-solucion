package edu.itba.class3.call;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Call {
	private final PhoneNumber originNumber;
	private final PhoneNumber destinationNumber;
	@Getter
	private final int durationInSeconds;
	private final CallCostCalculatorFactory costCalculatorFactory;

	public double calculateCost() {
		return this.costCalculatorFactory.create(this).calculateCost(this);
	}

	public boolean isNational() {
		return this.originNumber.isSameCountryAs(this.destinationNumber)
				&& !this.originNumber.isSameAreaAs(this.destinationNumber);
	}

	public boolean isLocal() {
		return this.originNumber.isSameCountryAs(this.destinationNumber)
				&& this.originNumber.isSameAreaAs(this.destinationNumber);
	}

	public boolean isInternational() {
		return !this.isNational() && !this.isLocal();
	}

}
