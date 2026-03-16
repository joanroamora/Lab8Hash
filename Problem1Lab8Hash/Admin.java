package Problem1Lab8Hash;
import java.util.*;

public class Admin {
	public static HashMap<Key, Student> processStudents(List<Student> students) {
		HashMap<Key, Student> mapaEstudiantes = new HashMap<>();
		for (Student s : students) {
			String nombre = s.getFirstName();
			String apellido = s.getLastName();
			Key llave = new Key(nombre, apellido);
			mapaEstudiantes.put(llave, s);
		}
		return mapaEstudiantes;
	}
}