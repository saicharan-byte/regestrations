package wizard.Registration.repository;

import wizard.Registration.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    Optional<Event> findByName(String name);

    boolean existsByName(String name);

    void deleteByName(String name);
}
