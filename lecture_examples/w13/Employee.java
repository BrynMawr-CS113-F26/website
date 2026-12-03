public class Employee {
  protected String name;

  public Employee(String name) {
    this.name = name;
  }

  public void describe() {
    System.out.println("Employee: " + name);
  }
}
