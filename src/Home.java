import java.text.DecimalFormat;

public class Home {
    private String firstName, lastName;
    private int footage;
    private double dwelling, contents, liability, commission;

    //Constructor
    public Home() {
        firstName = "";
        lastName = "";
        footage = 0;
        dwelling = 0.0;
        contents = 0.0;
        liability = 0.0;
    }

    private static final DecimalFormat df = new DecimalFormat("$#,###.00");


    public void setFirstName(String f) {
        firstName = f;
    }


    public void setLastName(String l) {
        lastName = l;
    }


    public void setContents(int c) {
        contents = c;
    }


    public void setDwelling(int d) {
        dwelling = d;
    }


    public void setFootage(int f) {
        footage = f;
    }


    public void setLiability(int l) {
        liability = l;
    }


    public double computeCommission() {
        commission = (liability * .30) + ((dwelling + contents) * .20);
        return commission;
    }

    public String toString() {
        String homeResult = "";

        homeResult = "Home Policy" + "\n";
        homeResult += "-----------" + "\n";
        homeResult += "Name: " + firstName + " " + lastName + "\n";
        homeResult += "Footage: " + footage + "\n";
        homeResult += "Dwelling: " + df.format(dwelling) + "\n";
        homeResult += "Contents: " + df.format(contents) + "\n";
        homeResult += "Liability: " + df.format(liability) + "\n";
        homeResult += "Commission: " + df.format(commission) + "\n";
        homeResult += "\n";
        return homeResult;
    }
}