package controllstatement;

public class nestedswitch {
	public static void main(String args[]) {
		int quali=1;
		char course='b';
		System.out.println("1.PG \n a.MBA \n b.MCA \n c.Mtech");
		System.out.println("2.UG \n a.BBA \n b.BCA \n c.BTECH");
		switch(quali) {
		case 1: System.out.println("PG");
		switch (course) {
		case 'a': System.out.println("MBA");
		break;
		case 'b': System.out.println("MCA");
		break;
		case 'c': System.out.println("Mtech");
		break;
		default: System.out.println("invalud value");
		break;
		}
		case 2:System.out.println("UG");
		switch(course) {
		case 'a': System.out.println("BBA");
		break;
		case 'b': System.out.println("BCA");
		break;
		case 'c': System.out.println("Btech");
		break;
		default: System.out.println("invalud value");
		break;
		}
		}
		
	}

}
