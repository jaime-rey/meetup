package dev.jaimerey.meetup.group;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final List<Group> groups = new ArrayList<>();

    public GroupController() {
        AtomicLong idCounter = new AtomicLong(1);
        groups.add( new Group(idCounter.getAndIncrement(),
                        "Java Developers",
                        "A group for Java developers",
                        "New York",
                        "John Doe",
                LocalDate.of(2010,3,15))
        );
        groups.add( new Group(idCounter.getAndIncrement(),
                            "Spring Boot Enthusiasts",
                            "A group for Spring Boot enthusiasts",
                            "San Francisco",
                            "Jane Smith",
                LocalDate.of(2011,6,1))
        );
        groups.add( new Group(idCounter.getAndIncrement(),
                            "Microservices Architects",
                            "A group for microservices architects",
                            "Chicago",
                            "Alice Johnson",
                LocalDate.of(2010,3,15))
        );
        groups.add( new Group(idCounter.getAndIncrement(),
                            "Cloud Computing Professionals",
                            "A group for cloud computing professionals",
                            "Seattle",
                            "Bob Brown",
                LocalDate.of(2010,3,15))
        );
        groups.add( new Group(idCounter.getAndIncrement(),
                            "DevOps Engineers",
                            "A group for DevOps engineers",
                            "Austin",
                            "Charlie Davis",
                LocalDate.of(2010,3,15))
        );
    }

    @GetMapping("/")
    public List<Group> getAllGroups() {
        return groups;
    }

    @GetMapping("/{id}")
    public Optional<Group> getGroupById(@PathVariable Long id) {
        return groups.stream()
                .filter(group -> group.id().equals(id))
                .findFirst();
    }

    @PostMapping("/")
    public void addGroup(@RequestBody Group group) {
        groups.add(group);
    }

    @DeleteMapping("/")
    void  deleteGroup(@RequestBody Group group) {
        groups.remove(group);
    }
}
