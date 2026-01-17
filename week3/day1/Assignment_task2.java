package week3.day1;

public class Assignment_task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strName="ManiSaiKumar";
		char[] strArray=strName.toCharArray();
		String strReverse="";
		for (int i = 0; i < strArray.length; i++) {
			 strReverse =strArray[i]+strReverse;
		}
	System.out.println("Original String :- "+strName);
	System.out.println("Reverse String :- "+strReverse);	
	}

}
