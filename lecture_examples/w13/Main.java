public class Main {
  public static void main(String[] args) {
    Employee e1 = new Employee("Alice");
    Employee e2 = new Manager("Bob");

    e1.describe();
    e2.describe();
  }
}
