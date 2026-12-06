
/**
 * Write a description of class FullTime here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FullTime extends Employee
{
   private double salary;
   /**
    * no arg constructor for objects of clas FullTime
    */
   public FullTime()
   {
       super();
       salary = 0.0;
   }
   /**
    * paramaterized  constructor for objects of clas FullTime
    */
   public FullTime(String name, int hireYear, String idNum, double salary)
   {
       super(name,hireYear,idNum);
       this.salary = salary;
   }
   /**
    * Sets the employee's salary
    * 
    * @param salary the employee's new salary
    */
   public void setSalary(double salary)
   {
       this.salary = salary;
   }
   /**
    * Gets the employee's salary.
    * 
    * @return the employee's salary
    */
   public double getSalary()
   {
       return salary;
   }
   /**
    * 
    */
   @Override
   public String toString()
   {
       String output = super.toString() + String.format("\nSalary:$%,.2f",salary);
       return output;
   }
}