package lk.ijse.mamsproject1.model;

public class user {
    private int userId;
    private String roleId;
    private String branchId;
    private String username;
    private String passwordHash;

    public user() {
    }

    public user(int userId, String roleId, String branchId, String username, String passwordHash) {
        this.userId = userId;
        this.roleId = roleId;
        this.branchId = branchId;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getRoleId() {
        return roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "user{" + "userId=" + userId + ", " + "roleId=" + roleId + ", " + "branchId=" + branchId + ", " + "username=" + username + ", " + "passwordHash=" + passwordHash + '}';
    }
}