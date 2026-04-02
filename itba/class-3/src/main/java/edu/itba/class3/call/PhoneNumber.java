package edu.itba.class3.call;

import lombok.Builder;

@Builder
public record PhoneNumber(int countryCode, int areaCode, int number) {
	boolean isSameCountryAs(final PhoneNumber other) {
		return this.countryCode() == other.countryCode();
	}

	boolean isSameAreaAs(final PhoneNumber other) {
		return this.areaCode() == other.areaCode();
	}

}
