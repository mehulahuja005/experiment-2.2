import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PartA {
	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();

		if (args != null && args.length > 0) {
			for (String token : args) {
				Integer value = parseInteger(token);
				if (value != null) {
					numbers.add(value); 
				}
			}
		} else {
			System.out.println("Enter integers separated by space (e.g., 10 20 30):");
			try (Scanner scanner = new Scanner(System.in)) {
				if (scanner.hasNextLine()) {
					String line = scanner.nextLine();
					for (String token : line.trim().split("\\s+")) {
						if (token.isEmpty()) continue;
						Integer value = parseInteger(token);
						if (value != null) {
							numbers.add(value);
						}
					}
				}
			}
		}

		// Demonstrate unboxing while summing
		long sum = 0L;
		for (Integer boxed : numbers) {
			int unboxed = boxed; // unboxing Integer -> int
			sum += unboxed;
		}

		System.out.println("Count: " + numbers.size());
		System.out.println("Sum: " + sum);
	}

	private static Integer parseInteger(String token) {
		try {
			return Integer.parseInt(token.trim()); // parsing String -> int, autoboxed to Integer on return
		} catch (NumberFormatException ex) {
			System.err.println("Skipping non-integer input: '" + token + "'");
			return null;
		}
	}
}



