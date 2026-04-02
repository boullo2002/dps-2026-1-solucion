package edu.itba.class4;

import edu.itba.class4.domain.Doctor;
import edu.itba.class4.domain.TimeSlot;
import lombok.RequiredArgsConstructor;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@RequiredArgsConstructor
public class ExternalDoctorAvailabilityService implements DoctorAvailabilityService {

  private final String baseUrl;
  private final HttpClient httpClient;

  @Override
  public boolean isDoctorAvailable(final Doctor doctor, final TimeSlot timeSlot) {
    try {
      final var request = HttpRequest.newBuilder()
          .uri(new URI(baseUrl + "/users/" + doctor.id()))
          .GET()
          .build();

      final var response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

      return response.statusCode() == 200;
    } catch (InterruptedException _) {
      Thread.currentThread().interrupt();
      return false;
    } catch (Exception _) {
      return false;
    }
  }
}
