package Percobaan3;

public class Member implements User {
  private int id;
  private String name;
  private String phoneNumber;

  // package-private: hanya bisa dibuat lewat Admin.addMember()
  Member(int id, String name, String phoneNumber) {
    this.id = id;
    this.name = name;
    this.phoneNumber = phoneNumber;
  }

  @Override
  public int getId() {
    return id;
  }

  @Override
  public String getName() {
    return name;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void memberDisplay() {
    System.out.println("ID        : " + id);
    System.out.println("Nama      : " + name);
    System.out.println("No. HP    : " + phoneNumber);
  }
}