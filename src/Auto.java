import java.text.DecimalFormat;

public class Auto {

    private String firstName, lastName, make, model;
    private double liability;
    private double collision;
    private double commission;

    //Auto Constructor
    public Auto(String first1, String last1, String make1, String model1, double liable1, double collision1) {

        firstName = first1;
        lastName = last1;
        make = make1;
        model = model1;
        liability = liable1;
        collision = collision1;
    }

    private static final DecimalFormat df = new DecimalFormat("$#,###.00");


    public double computeCommission() {
        commission = ((liability + collision) * (.30));
        return commission;
    }

    //To String
    public String toString() {
        String autoResult;

        autoResult = "Auto Policy" + "\n";
        autoResult += "-----------" + "\n";
        autoResult += "Name: " + firstName + " " + lastName + "\n";
        autoResult += "Make " + make + "\n";
        autoResult += "Model: " + model + "\n";
        autoResult += "Liability: " + df.format(liability) + "\n";
        autoResult += "Collision: " + df.format(collision) + "\n";
        autoResult += "Commission: " + df.format(commission) + "\n";
        autoResult += "\n";

        return autoResult;

    }
}
