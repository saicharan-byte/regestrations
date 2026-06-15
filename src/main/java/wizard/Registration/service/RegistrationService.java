package wizard.Registration.service;

import wizard.Registration.model.Registration;
import wizard.Registration.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    // Get all registrations
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    // Get registrations by student email
    public List<Registration> getRegistrationsByEmail(String email) {
        return registrationRepository.findByEmailIgnoreCase(email);
    }

    // Get registrations by event name
    public List<Registration> getRegistrationsByEvent(String eventName) {
        return registrationRepository.findByEventName(eventName);
    }

    // Add a new registration
    public Registration addRegistration(String studentName, String eventName, String email, String phone) {
        Registration registration = new Registration(studentName, eventName, email, phone);
        return registrationRepository.save(registration);
    }

    // Cancel a registration
    @Transactional
    public void cancelRegistration(String email, String eventName) {
        registrationRepository.deleteByEmailIgnoreCaseAndEventName(email, eventName);
    }
}
