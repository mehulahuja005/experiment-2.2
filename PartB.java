import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class PartB {
	public static void main(String[] args) {
		String fileName = (args != null && args.length >= 4) ? args[3] : "student.dat";

		Student student = null;
		if (args != null && args.length >= 3) {
			try {
				int id = Integer.parseInt(args[0]);
				String name = args[1];
				double gpa = Double.parseDouble(args[2]);
				student = new Student(id, name, gpa);
			} catch (NumberFormatException ex) {
				System.err.println("Invalid number in arguments. Falling back to interactive input.");
			}
		}

		if (student == null) {
			try (Scanner scanner = new Scanner(System.in)) {
				System.out.print("Enter student id (int): ");
				int id = Integer.parseInt(scanner.nextLine().trim());
				System.out.print("Enter student name: ");
				String name = scanner.nextLine().trim();
				System.out.print("Enter student GPA (double): ");
				double gpa = Double.parseDouble(scanner.nextLine().trim());
				System.out.print("Enter output filename [student.dat]: ");
				String inputFile = scanner.nextLine().trim();
				if (!inputFile.isEmpty()) {
					fileName = inputFile;
				}
				student = new Student(id, name, gpa);
			}
		}

		File file = new File(fileName);
		serializeStudent(student, file);
		Student restored = deserializeStudent(file);
		System.out.println("Serialized to: " + file.getAbsolutePath());
		System.out.println("Deserialized object: " + restored);
	}

	private static void serializeStudent(Student student, File file) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
			oos.writeObject(student);
			System.out.println("Student serialized successfully.");
		} catch (IOException e) {
			System.err.println("Failed to serialize student: " + e.getMessage());
		}
	}

	private static Student deserializeStudent(File file) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
			Object obj = ois.readObject();
			if (obj instanceof Student) {
				return (Student) obj;
			} else {
				System.err.println("File did not contain a Student object.");
			}
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Failed to deserialize student: " + e.getMessage());
		}
		return null;
	}
}


