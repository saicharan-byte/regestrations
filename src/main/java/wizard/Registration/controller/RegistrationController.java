package wizard.Registration.controller;

import wizard.Registration.model.Registration;
import wizard.Registration.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    // GET /api/registrations - Get all registrations
    @GetMapping
    public ResponseEntity<List<Registration>> getAllRegistrations() {
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    // GET /api/registrations/student/{email} - Get registrations by student email
    @GetMapping("/student/{email}")
    public ResponseEntity<List<Registration>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(registrationService.getRegistrationsByEmail(email));
    }

    // GET /api/registrations/event/{eventName} - Get registrations by event
    @GetMapping("/event/{eventName}")
    public ResponseEntity<List<Registration>> getByEvent(@PathVariable String eventName) {
        return ResponseEntity.ok(registrationService.getRegistrationsByEvent(eventName));
    }

    // POST /api/registrations - Create a new registration
    @PostMapping
    public ResponseEntity<Map<String, Object>> addRegistration(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String studentName = request.get("studentName");
        String eventName = request.get("eventName");
        String email = request.get("email");
        String phone = request.get("phone");

        Registration registration = registrationService.addRegistration(studentName, eventName, email, phone);
        response.put("success", true);
        response.put("registration", registration);
        return ResponseEntity.ok(response);
    }

    // DELETE /api/registrations/{email}/{eventName} - Cancel a registration
    @DeleteMapping("/{email}/{eventName}")
    public ResponseEntity<Map<String, Object>> cancelRegistration(
            @PathVariable String email, @PathVariable String eventName) {
        Map<String, Object> response = new HashMap<>();
        registrationService.cancelRegistration(email, eventName);
        response.put("success", true);
        response.put("message", "Registration cancelled successfully");
        return ResponseEntity.ok(response);
    }
}
