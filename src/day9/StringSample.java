package day9;

public class StringSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 = "Guvi";
		String str2 = "Geek";
		//below methods are only available for primitive data type
		//like string and array not for non-primitive like int float double etc
		System.out.println(str1.concat(str2));
		System.out.println(str1.charAt(1));
		System.out.println(str1.contains("uv"));
		System.out.println(str1.equals(str2));
		System.out.println(str1.indexOf("u"));
	}
}
