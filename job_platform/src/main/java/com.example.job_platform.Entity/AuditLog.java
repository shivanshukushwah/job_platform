package.com.example.job_platform.Entity;    
import com.example.job_platform.Enum.*;


@Entity
@Table(name = "audit_logs")
public class AuditLog {
      
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   private String action;
   private String actor;
   private String target;
   private LocalDateTime timestamp;

   private String module;

    public AuditLog() {
    }
    public AuditLog(Long id, String action, String actor, String target, LocalDateTime timestamp, String module) {
        this.id = id;
        this.action = action;
        this.actor = actor;
        this.target = target;
        this.timestamp = timestamp;
        this.module = module;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getAction() {
        return action;
    }
    public void setAction(String action) {
        this.action = action;
    }
    public String getActor() {
        return actor;
    }
    public void setActor(String actor) {
        this.actor = actor;
    }
    public String getTarget() {
        return target;
    }
    public void setTarget(String target) {
        this.target = target;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    public String getModule() {
        return module;
    }
    public void setModule(String module) {
        this.module = module;
    }
    
}
