package foodie;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import javax.swing.JOptionPane;

/** Logged-in user, current order and small text-file helpers. */
public class Session {
	static String customerId, ownerId, orderDetails = "";

	static String clean(String s) {
		return s.trim().replaceAll("\\s+", "_");
	}

	static void msg(String s) {
		JOptionPane.showMessageDialog(null, s);
	}

	static List<String> lines(String file) {
		try {
			return new ArrayList<>(Files.readAllLines(Paths.get(file)));
		} catch (IOException e) {
			return new ArrayList<>();
		}
	}

	static String[] find(String file, String key) {
		String[] found = null;
		for (String l : lines(file))
			if (l.startsWith(key + " "))
				found = l.split(" ");
		return found;
	}

	static void write(String file, List<String> all) {
		try {
			Files.write(Paths.get(file), all);
		} catch (IOException e) {
			msg("Could not save " + file);
		}
	}

	static void add(String file, String line) {
		List<String> all = lines(file);
		all.add(line);
		write(file, all);
	}

	static void put(String file, String key, String... values) {
		List<String> all = lines(file);
		all.removeIf(l -> l.startsWith(key + " "));
		all.add(key + " " + String.join(" ", values));
		write(file, all);
	}
}
