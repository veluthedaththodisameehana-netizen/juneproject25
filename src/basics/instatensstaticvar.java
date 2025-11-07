package basics;

public class instatensstaticvar {
	String Name;
	int age;
	String Email;
	static String Course="Testing";
	public static void main(String args[]) {
		instatensstaticvar stud1 = new instatensstaticvar();
		System.out.println("studentName="+(stud1.Name="Anju"));
		System.out.println("studentAge="+(stud1.age=20));
		System.out.println("studentEmail="+(stud1.Email="Anju123@gmail.com"));
		System.out.println("Course="+(stud1.Course="testing"));
		
		
		instatensstaticvar stud2 = new instatensstaticvar();
		System.out.println("studentName="+(stud2.Name="Devan"));
		System.out.println("studentAge="+(stud2.age=30));
		System.out.println("studentEmail="+(stud2.Email="Devankuttan@gmail.com"));
		System.out.println("Course="+(stud2.Course="Developer"));
		
		instatensstaticvar stud3 = new instatensstaticvar();
		System.out.println("studentName="+(stud3.Name="Arya"));
		System.out.println("studentAge="+(stud3.age=25));
		System.out.println("studentEmail="+(stud3.Email="Aryadev@gmail.com"));
		System.out.println("Course="+Course);
				
	}


}
