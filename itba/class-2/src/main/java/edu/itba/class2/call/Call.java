package edu.itba.class2.call;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public abstract class Call {
	private int originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
			destinationPhoneNumber, durationInSeconds;

	public abstract double calculateCost();

	public abstract boolean isNational();

	public abstract boolean isLocal();

	public abstract boolean isInternational();
}
