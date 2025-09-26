import java.text.DecimalFormat;

public class Life {

    private static String firstName, lastName; //static so we can change these with setter methods
    private static int age;
    private double commission, term;

    private static final DecimalFormat df = new DecimalFormat("$#,###.00");


    public Life(String first, String last, int a, int t) {
        firstName = first;
        lastName = last;
        age = a;
        term = t;
    }


    public double computeCommission() {
        commission = (term * .20);
        return commission;
    }


    public String getFirstName()//allows changes to be made to static variables
    {
        return firstName;
    }


    public String getLastName() {
        return lastName;
    }


    public int getAge() {
        return age;
    }


    public double getTerm() {
        return term;
    }


    public String toString() {
        String lifeResult = "";

        lifeResult += "Life Policy" + "\n";
        lifeResult += "-----------" + "\n";
        lifeResult += "Name: " + firstName + " " + lastName + "\n";
        lifeResult += "Age: " + age + "\n";
        lifeResult += "Term: " + df.format(term) + "\n";
        lifeResult += "Commission: " + df.format(commission) + "\n";
        lifeResult += "\n";
        return lifeResult;

    }
}