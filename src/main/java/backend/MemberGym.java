package backend;

public class MemberGym {
    private String name;
    private int age;
    private String packageType;

    // Constructor
    public MemberGym(String name, int age, String packageType) {
        this.name = name;
        this.age = age;
        this.packageType = packageType;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPackageType() {
        return packageType;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }
}
