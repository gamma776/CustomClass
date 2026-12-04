public class campFireSiteTester {
public static void main (String [] args) {
Lighter hilighter = new Lighter("hilighter");

CampFireSite yeah = new CampFireSite("yeah", 5, 30, true, hilighter);
System.out.println(yeah.getName());
}
}