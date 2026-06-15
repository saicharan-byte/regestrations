package wizard.Registration.controller;

import wizard.Registration.model.Event;
import wizard.Registration.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    @Autowired
    private EventService eventService;

    // GET /api/events - Get all events
    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    // POST /api/events - Create a new event
    @PostMapping
    public ResponseEntity<Map<String, Object>> addEvent(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            String name = request.get("name");
            String eventDate = request.get("date");
            Event event = eventService.addEvent(name, eventDate);
            response.put("success", true);
            response.put("event", event);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // DELETE /api/events/{name} - Delete an event by name
    @DeleteMapping("/{name}")
    public ResponseEntity<Map<String, Object>> removeEvent(@PathVariable String name) {
        Map<String, Object> response = new HashMap<>();
        eventService.removeEvent(name);
        response.put("success", true);
        response.put("message", "Event deleted successfully");
        return ResponseEntity.ok(response);
    }
}
