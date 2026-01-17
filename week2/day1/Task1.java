package week2.day1;

public class Task1 {

	
	public void launchBrowser(String browserName) {
		System.out.println(browserName);
	}
	public String loadUrl(String strUrl) {
		
		return strUrl;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Task1 BrowserDetails=new Task1();
		BrowserDetails.launchBrowser("Chrome");
		
		String strURL= BrowserDetails.loadUrl("URL Loaded Successfully in Chrome");
		
		System.out.println(strURL);
		
	}

}
