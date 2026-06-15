package wizard.Registration.config;

import wizard.Registration.model.Menus;
import wizard.Registration.model.Roles;
import wizard.Registration.model.RolesMapping;
import wizard.Registration.model.User;
import wizard.Registration.repository.EventRepository;
import wizard.Registration.repository.MenusRepository;
import wizard.Registration.repository.RolesRepository;
import wizard.Registration.repository.RolesMappingRepository;
import wizard.Registration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private MenusRepository menusRepository;

    @Autowired
    private RolesMappingRepository rolesMappingRepository;

    @Override
    public void run(String... args) {

        // Seed Roles if not exist
        if (rolesRepository.count() == 0) {
            Roles userRole = new Roles();
            userRole.setRole(1L);
            userRole.setRolename("User");
            rolesRepository.save(userRole);

            Roles adminRole = new Roles();
            adminRole.setRole(2L);
            adminRole.setRolename("Admin");
            rolesRepository.save(adminRole);

            System.out.println("✅ Roles seeded: 1=User, 2=Admin");
        }

        // Seed Menus if not exist
        if (menusRepository.count() == 0) {
            Menus m4 = new Menus();
            m4.setMid(4L);
            m4.setIcon("user.png");
            m4.setMenu("User Manager");
            menusRepository.save(m4);

            Menus m5 = new Menus();
            m5.setMid(5L);
            m5.setIcon("user.png");
            m5.setMenu("Profile");
            menusRepository.save(m5);

            System.out.println("✅ Menus seeded: 4=User Manager, 5=Profile");
        }

        // Seed RolesMapping if not exist
        if (rolesMappingRepository.count() == 0) {
            // User (role=1) gets Profile menu only
            RolesMapping rm1 = new RolesMapping();
            rm1.setRole(1L);
            rm1.setMid(5L);
            rolesMappingRepository.save(rm1);

            // Admin (role=2) gets User Manager + Profile
            RolesMapping rm2 = new RolesMapping();
            rm2.setRole(2L);
            rm2.setMid(4L);
            rolesMappingRepository.save(rm2);

            RolesMapping rm3 = new RolesMapping();
            rm3.setRole(2L);
            rm3.setMid(5L);
            rolesMappingRepository.save(rm3);

            System.out.println("✅ RolesMapping seeded");
        }

        // Seed default Admin user if not exists
        if (userRepository.checkByEmail("admin@eventhub.com") == null) {
            User admin = new User();
            admin.setFullname("Admin");
            admin.setPhone("0000000000");
            admin.setEmail("admin@eventhub.com");
            admin.setPassword("admin123");
            admin.setRole(2);   // Admin
            admin.setStatus(1); // Active
            userRepository.save(admin);
            System.out.println("✅ Default Admin user seeded: admin@eventhub.com / admin123");
        }

        // Seed sample events if no events exist
        if (eventRepository.count() == 0) {
            eventRepository.save(new wizard.Registration.model.Event("Tech Summit 2026", "2026-06-15"));
            eventRepository.save(new wizard.Registration.model.Event("AI Workshop", "2026-06-22"));
            eventRepository.save(new wizard.Registration.model.Event("Hackathon Spring 2026", "2026-07-10"));
            System.out.println("✅ Sample events seeded");
        }
    }
}
