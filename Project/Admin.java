public class Admin extends User {
    private String permissions;

    public Admin(String userId, String username, String password, String permissions) {
        super(userId, username, password);
        this.permissions = permissions;
    }

    public String getPermissions() {
        return permissions;
    }

    // Can perform high-level admin tasks but not cafeteria-specific tasks
    public void manageSystem() {
        System.out.println("System-level management by admin.");
    }
}
