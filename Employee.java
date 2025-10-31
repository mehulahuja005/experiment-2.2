import java.util.Objects;

public class Employee {
	private final int id;
	private final String name;
	private final String department;
	private final double salary;

	public Employee(int id, String name, String department, double salary) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public String toCsv() {
		String safeName = name == null ? "" : name.replace(',', ' ');
		String safeDept = department == null ? "" : department.replace(',', ' ');
		return id + "," + safeName + "," + safeDept + "," + salary;
	}

	public static Employee fromCsv(String line) {
		if (line == null) return null;
		String[] parts = line.split(",", -1);
		if (parts.length < 4) return null;
		try {
			int id = Integer.parseInt(parts[0].trim());
			String name = parts[1].trim();
			String dept = parts[2].trim();
			double salary = Double.parseDouble(parts[3].trim());
			return new Employee(id, name, dept, salary);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	@Override
	public String toString() {
		return "Employee{" +
			"id=" + id +
			", name='" + name + '\'' +
			", department='" + department + '\'' +
			", salary=" + salary +
			'}';
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Employee)) return false;
		Employee employee = (Employee) o;
		return id == employee.id && Double.compare(employee.salary, salary) == 0 && Objects.equals(name, employee.name) && Objects.equals(department, employee.department);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, department, salary);
	}
}


