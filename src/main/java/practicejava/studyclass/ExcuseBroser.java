package practicejava.studyclass;
public class ExcuseBroser {
    public static void main(String[] args) {
        Browser browser = Browser.CHROME;
        System.out.println("Browser: " + browser.getFullName());
        System.out.println("Version: " + browser.getVersion());
        System.out.println("Info: " + browser.toString());
    }
}



