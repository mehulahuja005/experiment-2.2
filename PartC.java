import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PartC {
	private static final String DEFAULT_CSV = "employees.csv";

	public static void main(String[] args) {
		String csvPath = DEFAULT_CSV;
		if (args != null && args.length >= 1 && !args[0].trim().isEmpty()) {
			csvPath = args[0].trim();
		}

		try (Scanner scanner = new Scanner(System.in)) {
			while (true) {
				printMenu(csvPath);
				String choice = scanner.nextLine().trim();
				switch (choice) {
					case "1":
						Employee emp = promptEmployee(scanner);
						if (emp != null) {
							appendEmployee(csvPath, emp);
							System.out.println("Employee saved.\n");
						}
						break;
					case "2":
						List<Employee> all = readAll(csvPath);
						if (all.isEmpty()) {
							System.out.println("No employees found.\n");
						} else {
							System.out.println("Employees:");
							for (Employee e : all) {
								System.out.println(" - " + e);
							}
							System.out.println();
						}
						break;
					case "3":
						System.out.println("Exiting. File: " + new File(csvPath).getAbsolutePath());
						return;
					default:
						System.out.println("Invalid choice. Please try again.\n");
				}
			}
		}
	}

	private static void printMenu(String csvPath) {
		System.out.println("==============================");
		System.out.println("Employee Management (CSV): " + csvPath);
		System.out.println("1) Add Employee");
		System.out.println("2) Display All Employees");
		System.out.println("3) Exit");
		System.out.print("Enter choice: ");
	}

	private static Employee promptEmployee(Scanner scanner) {
		try {
			System.out.print("Enter ID (int): ");
			int id = Integer.parseInt(scanner.nextLine().trim());
			System.out.print("Enter Name: ");
			String name = scanner.nextLine().trim();
			System.out.print("Enter Department: ");
			String dept = scanner.nextLine().trim();
			System.out.print("Enter Salary (double): ");
			double salary = Double.parseDouble(scanner.nextLine().trim());
			return new Employee(id, name, dept, salary);
		} catch (NumberFormatException ex) {
			System.out.println("Invalid number entered. Cancelled adding employee.\n");
			return null;
		}
	}

	private static void appendEmployee(String csvPath, Employee emp) {
		boolean fileExists = new File(csvPath).exists();
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvPath, true))) {
			if (!fileExists) {
				writer.write("id,name,department,salary");
				writer.newLine();
			}
			writer.write(emp.toCsv());
			writer.newLine();
		} catch (IOException e) {
			System.out.println("Failed to write to file: " + e.getMessage());
		}
	}

	private static List<Employee> readAll(String csvPath) {
		List<Employee> result = new ArrayList<>();
		File f = new File(csvPath);
		if (!f.exists()) return result;
		try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
			String line;
			boolean isHeader = true;
			while ((line = reader.readLine()) != null) {
				if (isHeader) {
					isHeader = false;
					continue;
				}
				Employee e = Employee.fromCsv(line);
				if (e != null) result.add(e);
			}
		} catch (IOException e) {
			System.out.println("Failed to read file: " + e.getMessage());
		}
		return result;
	}
}


