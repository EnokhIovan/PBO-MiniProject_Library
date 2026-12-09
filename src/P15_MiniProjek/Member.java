package P15_MiniProjek;

public class Member implements User {
  private int id;
  private String name;
  private String phoneNumber;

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
  public void memberDisplay() {
    System.out.printf(
      "ID\t\t : %d%nNama\t : %s%nNo. Telp : %s%n",
      id, name, phoneNumber);
  }
}
