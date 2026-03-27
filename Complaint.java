public class Complaint {

    private int id;
    private String description;
    private String status;
    private String username;

    public Complaint(int id, String description, String username) {
        this.id = id;
        this.description = description;
        this.username = username;
        this.status = "Pending";
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getUsername() { return username; }

    public void setStatus(String status) {
        this.status = status;
    }
}