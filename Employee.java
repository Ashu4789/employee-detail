public class Employee {
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }


    public String toString() {
        return String.format("ID: %d, Name: %s, Department: %s", id, name, department);
    }

    private String phone;

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public static void main(String[] args) {
        Employee e = new Employee(101, "Alice Johnson", "Engineering");
        e.setPhone("555-123-4567");
        System.out.println(e);
        System.out.println("Phone: " + e.getPhone());
    }
}