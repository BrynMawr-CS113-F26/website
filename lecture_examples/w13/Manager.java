public class Manager extends Employee {
  public Manager(String name) {
    super(name);
  }

  @Override
  public void describe() {
    System.out.println("Manager: " + name);
  }
}
