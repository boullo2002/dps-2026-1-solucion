package edu.itba.class2.call;

public class InternationalCall extends Call {
	public InternationalCall(int originCountryCode, int originAreaCode, int originPhoneNumber,
			int destinationCountryCode, int destinationAreCode, int destinationPhoneNumber, int durationInSeconds) {
		super(originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
				destinationPhoneNumber, durationInSeconds);
	}

	@Override
	public double calculateCost() {
		return 1;
	}

	@Override
	public boolean isNational() {
		return false;
	}

	@Override
	public boolean isLocal() {
		return false;
	}

	@Override
	public boolean isInternational() {
		return true;
	}
}
