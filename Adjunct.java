
/**
 * Program represents an adjunct employee with hours worked 
 * and an hourly rate.
 *
 * @author Nicole Rodriguez
 * @version v1.0
 * @since 12/5/2026
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * no arg Constructor for objects of class Adjunct
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }
    /**
     * parameterized Constructor for objects of class Adjunct
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super(name,hireYear,idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }
    /**
     * Computes salary based on hours * hourly rate 
     * 
     * @return hours * hourly rate
     */
    public double getSalary()
    {
        return hours*hrRate;
    }
    /**
     * 
     */
    @Override
    public String toString()
    {
        String output = super.toString() + "\nHours: "+ hours + String.format(", Hourly Rate: %.2f", hrRate)+
        String.format(", Salary: $%, .2f", getSalary());
        return output;
    }

}