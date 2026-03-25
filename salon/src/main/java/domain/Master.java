package domain;

public class Master {

    private Long id;
    private String fullName;
    private String position;
    private String phone;

    public Master() {}

    public Master(String fullName, String position, String phone) {
        this.fullName = fullName;
        this.position = position;
        this.phone = phone;
    }

    public Master(Long id, String fullName, String position, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "Master { id=" + id + ", fullName=" + fullName +
                ", position=" + position + ", phone=" + phone + " }";
    }
}