package edu.itba.class4.domain;

import java.time.Duration;
import java.time.LocalDateTime;

public record TimeSlot(LocalDateTime start, Duration duration) {
  public boolean overlaps(TimeSlot timeSlot) {
    return this.start.isBefore(timeSlot.start().plus(timeSlot.duration()))
            && timeSlot.start().isBefore(this.start.plus(this.duration));
  }
}
