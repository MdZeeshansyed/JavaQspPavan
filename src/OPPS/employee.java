package OPPS;

public class employee {
	String name;
	int emp_id;
	String designation;
	double salary;
	int mobile_no;
	//behaviour
	
	void designation(String arg) {
		System.out.println("update designation");
		designation=arg;
	}
	void salary(double arg) {
		System.out.println("updating salary");
		salary=arg;
	}
	
	void details() {
		System.out.println("Name: "+name+"emp id: "+emp_id+"designation: "+ designation+"salary: "+salary+"mobile no: "+mobile_no);
	}

}
class main2 {
	public static void main(String[] arg) {
		employee em = new employee();
		em.name="Mohan";
		em.designation="QA";
		
	}
}
