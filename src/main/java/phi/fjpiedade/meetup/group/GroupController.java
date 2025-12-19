package phi.fjpiedade.meetup.group;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/groups")
class GroupController {

    private List<Group> groups = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public GroupController() {
        groups.add(new Group(
                idCounter.getAndIncrement(),
                "Cleveland Java User Group",
                "A community ...",
                "Cleveland",
                "Dan Vega",
                LocalDate.of(2025,12,17)
                ));
    }

    @GetMapping("/")
    List<Group> getAllGroups(){
        return groups;
    }

    @GetMapping("/{id}")
    Optional<Group> getGroupById(@PathVariable Long id){
        return groups.stream()
                .filter((Group g) -> g.id().equals(id))
                .findFirst();
    }
}
