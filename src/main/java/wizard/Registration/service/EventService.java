package wizard.Registration.service;

import wizard.Registration.model.Event;
import wizard.Registration.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // Get all events
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Add a new event
    public Event addEvent(String name, String eventDate) {
        if (eventRepository.existsByName(name)) {
            throw new RuntimeException("Event with this name already exists");
        }
        Event event = new Event(name, eventDate);
        return eventRepository.save(event);
    }

    // Remove an event by name
    @Transactional
    public void removeEvent(String name) {
        eventRepository.deleteByName(name);
    }
}
