package day11;

public class Employee {
	
	public Employee(int id, String firstname, String lastname, int salary) {
		super();
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getName() {
		return firstname+" "+lastname;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public int getAnnualSalary() {
		return salary*12;
	}
	
	public int raiseSalary(int percent) {
		salary = salary+ (salary * percent /100);
		return salary;
	}

	   @Override
	    public String toString() {
	        return "Employee[id=" + id +
	               ", name=" + getName() +
	               ", salary=" + salary + "]";
	    }

	
	private int id;
	private String firstname;
	private String lastname;
	private int salary;
	
}
