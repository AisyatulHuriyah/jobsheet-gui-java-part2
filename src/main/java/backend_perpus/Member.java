package backend_perpus;

public class Member {
    private int id;
    private String name;
    private String address;
    private String noHp;
    private String typeMember;
    private String email;   // Kolom baru
    private String status;  // Kolom baru

    // Constructor untuk INSERT (tanpa ID)
    public Member(String name, String address, String noHp, String typeMember, String email, String status) {
        this.name = name;
        this.address = address;
        this.noHp = noHp;
        this.typeMember = typeMember;
        this.email = email;
        this.status = status;
    }

    // Constructor untuk SELECT/UPDATE (dengan ID)
    public Member(int id, String name, String address, String noHp, String typeMember, String email, String status) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.noHp = noHp;
        this.typeMember = typeMember;
        this.email = email;
        this.status = status;
    }

    // Getter & Setter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getNoHp() { return noHp; }
    public String getTypeMember() { return typeMember; }
    public String getEmail() { return email; }
    public String getStatus() { return status; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
    public void setTypeMember(String typeMember) { this.typeMember = typeMember; }
    public void setEmail(String email) { this.email = email; }
    public void setStatus(String status) { this.status = status; }
}