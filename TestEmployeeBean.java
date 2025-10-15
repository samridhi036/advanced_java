public class TestEmployeeBean {
    public static void main(String[] args) {
        EmployeeBean emp = new EmployeeBean();

        emp.setId(1001);
        emp.setName("Samridhi");
        emp.setSalary(51225.4);

        System.out.println("Employee Info:");
        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
    }
}
