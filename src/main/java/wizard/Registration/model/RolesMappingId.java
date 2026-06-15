package wizard.Registration.model;

import java.io.Serializable;
import java.util.Objects;

public class RolesMappingId implements Serializable {

    private Long role;
    private Long mid;

    public RolesMappingId() {}

    public RolesMappingId(Long role, Long mid) {
        this.role = role;
        this.mid = mid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RolesMappingId that = (RolesMappingId) o;
        return Objects.equals(role, that.role) && Objects.equals(mid, that.mid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(role, mid);
    }
}
