import com.example.job_platform.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.job_platform.Entity.User;
public class UserRepository extends JpaRepository<User, Long> {
    
    User findByEmail(String email);
    
    
}
