package phi.fjpiedade.meetup.group;

import java.time.LocalDate;

public record Group(Long id, String name, String description, String city, String organizer, LocalDate createDate) {
}