package week2.day1;

public class Task1Main {
	public static void main(String[] args) {
		Task1 BrowserDetails=new Task1();
		BrowserDetails.launchBrowser("Edge");
		
		String strURL= BrowserDetails.loadUrl("URL Loaded Successfully in Edge");
		
		System.out.println(strURL);
	}

}
