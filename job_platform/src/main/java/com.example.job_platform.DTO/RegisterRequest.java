import com.example.job_platform.DTO;
import com.example.job_platform.Enum.Role;
public class RegisterRequest {
    
    public long id;
    public String name;
    public String email;
    public String password;
    public Role role;


    public RegisterRequest() {(long id, String name, String email, String password, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
