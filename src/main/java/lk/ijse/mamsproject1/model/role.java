package lk.ijse.mamsproject1.model;

public class role {
    private String roleId;
    private String roleName;

    public role() {
    }

    public role(String roleId, String roleName) {
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    @Override
    public String toString() {
        return "role{" + "roleId=" + roleId + ", " + "roleName=" + roleName + '}';
    }
}