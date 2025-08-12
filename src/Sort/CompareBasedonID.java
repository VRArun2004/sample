package Sort;

import model.Employee;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
public class CompareBasedonID implements Comparator<Map.Entry<Integer,Employee>>{

	@Override
	public int compare(Entry<Integer, Employee> e1, Entry<Integer, Employee> e2) {
		return e2.getValue().getEmpId() - e1.getValue().getEmpId();
	}

}
