package backend_perpus;

public class Member {
    private int id;
    private String name;
    private String address;
    private String noHp;
    private String typeMember;

    public Member(String name, String address, String noHp, String typeMember) {
        this.name = name;
        this.address = address;
        this.noHp = noHp;
        this.typeMember = typeMember;
    }

    public Member(int id, String name, String address, String noHp, String typeMember) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.noHp = noHp;
        this.typeMember = typeMember;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getNoHp() { return noHp; }
    public String getTypeMember() { return typeMember; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
    public void setTypeMember(String typeMember) { this.typeMember = typeMember; }
}