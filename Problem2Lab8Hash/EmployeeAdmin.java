package Problem2Lab8Hash;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class EmployeeAdmin {

	public static List<Employee> prepareReport(HashMap<String, Employee> table, List<String> socSecNums) {
		List<Employee> filteredEmployees = new ArrayList<>();

		for (String ssn : socSecNums) {

			if (table.containsKey(ssn)) {
				Employee e = table.get(ssn);


				if (e.getSalary() > 80000) {
					filteredEmployees.add(e);
				}
			}
		}


		Collections.sort(filteredEmployees, new EmployeeComparator());


		return filteredEmployees;
	}
}