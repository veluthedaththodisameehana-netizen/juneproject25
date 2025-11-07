package string;

public class stringwrk {

	public static void main(String[] args) {
		char a[]={'H','E','L','L','O'};  
		System.out.println(a);	// TODO Auto-generated method stub

		String name[]={"sameehana","gouri","athulya","mega"};
		System.out.println(name[2]);
		for(int i =0; i<name.length; i++);
		System.out.println(name[3]);
		
		String fname="Anu";
		String lname="kumar";
		System.out.println(fname+lname);
		
		
		//String s="lum";
		//String s1="lum";
		//System.out.println(s==s1);
		
		//new keyword
		String s2=new String ("lum");
		String s3=new String ("lum");
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		
		//immutable
		
		String value="luminar";
		value=value.concat("opens in thirur");
		System.out.println(value);
		
		//string buffer & builder
		
		StringBuilder name1=new StringBuilder("sameehana");
		StringBuffer name2=new StringBuffer("satheesh");
		name1.append(name2);
		System.out.println(name1);
		name1.append("house");
		System.out.println(name1);
		
		//length()
		String name3="sameehana";
		System.out.println(name3.length());
		
		//charAt()
		String name4="jonykurian";
		char c=name4.charAt(4);
		System.out.println(c);
		
		//compareTo
		
		String r1="hello";
		String r2="hello";
		String r3="meklo";
		String r4="hemlo";
		String r5="flag";
		System.out.println(r1.compareTo(r2));
		System.out.println(r1.compareTo(r3));
		System.out.println(r1.compareTo(r4));
		System.out.println(r1.compareTo(r5));
		
		//concat
		String s6="gopal";
		String s7="smrithi";
		System.out.println(s6.concat(s7));
		
		//contains
		String s="java is a high level object oriented programming language";
		System.out.println(s.contains("programming language"));
		System.out.println(s.contains("sun microsystem"));
		
		//equals
		
		String s8="hello";
		String s9="hello";
		String s10="HELLO";
		String s11="hi";
		String s12="hello";
		System.out.println(s8.equals(s9));
		System.out.println(s8.equals(s10));
		System.out.println(s8.equals(s11));
		System.out.println(s8.equals(s12));
		
		
	// equalignorecase()
		
		String s13="hello";
		String s14="hello";
		String s15="HELLO";
		System.out.println(s13.equalsIgnoreCase(s15));
		
		//lowercase
		String o1="SAMEEHANA";
		System.out.println(o1.toLowerCase());
		
		//uppercase
		String o2="sameehana";
		System.out.println(o2.toUpperCase());
		
		//getbytes
		
		String n="sameehana";
		byte b[]=n.getBytes();
		for (int i=0; i<b.length; i++);
		System.out.println(b[i]);
		
		

	}}
