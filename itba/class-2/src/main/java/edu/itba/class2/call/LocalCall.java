package edu.itba.class2.call;

public class LocalCall extends Call {
	public LocalCall(int originCountryCode, int originAreaCode, int originPhoneNumber, int destinationCountryCode,
			int destinationAreCode, int destinationPhoneNumber, int durationInSeconds) {
		super(originCountryCode, originAreaCode, originPhoneNumber, destinationCountryCode, destinationAreCode,
				destinationPhoneNumber, durationInSeconds);
	}

	@Override
	public double calculateCost() {
		return 0.2;
	}

	@Override
	public boolean isNational() {
		return false;
	}

	@Override
	public boolean isLocal() {
		return true;
	}

	@Override
	public boolean isInternational() {
		return false;
	}
}
