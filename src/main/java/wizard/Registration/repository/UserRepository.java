package wizard.Registration.repository;

import wizard.Registration.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query("select U.id from User U where U.email=:email")
    public Object checkByEmail(@Param("email") String email);

    @Query("select U from User U where U.email=:username and U.password=:password")
    public Object validateCredentials(@Param("username") String username, @Param("password") String password);

    @Query("select U from User U where U.email=:email")
    public Object findByEmail(@Param("email") String email);

    @Query("select M from Menus M join RolesMapping R on M.mid=R.mid where R.role=:role")
    public List<Object> getMenus(@Param("role") Long role);

    @Query("select U,R from User U left join Roles R on U.role=R.role where U.email=:email")
    public Object getProfile(@Param("email") String email);

    @Query("select U from User U where lower(U.fullname) like concat('%', lower(:key), '%') or lower(U.email) like concat('%', lower(:key), '%')")
    public java.util.List<Object> searchUser(@Param("key") String key);

    boolean existsByEmailIgnoreCase(String email);
}
