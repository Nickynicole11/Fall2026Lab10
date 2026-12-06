
/**
 * Represents an employee with a hire year and ID number
 *
 * @author Nicole Rodriguez
 * @version v1.0
 * @since 12/05/2026
 */
public class Employee extends Person
{
   private int hireYear;
   private String idNum;
   
   /**
    * No arg Constructor for objects of class Employee
    */
   public Employee()
   {
       super();
       hireYear = 0;
       idNum = "Onboarding";
   }
    
   /**
    * parameterized  Constructor for objects of class Employee
    * 
    * @param name Name of person
    * @param hireYear Year of employee hired
    * @param idNum Employee ID number
    */
   public Employee(String name, int hireYear, String idNum)
   {
       super(name);
       this.hireYear = hireYear;
       this.idNum = idNum;
   }
   
   /**
    * Overrides equal method to determine if 2 employees are the 
    * same based on matching idNumbers.
    * 
    * @param o argument passed in to see if it matches idNum
    * @return boolean true if idNums match
    */
   public boolean equals (Object o)
   {
       boolean isEqual = false;
       if(o != null && getClass() == o.getClass())
       {
           Employee copy = (Employee)o;
           if(idNum.equalsIgnoreCase(copy.idNum))
           isEqual = true;
       }
       return isEqual;
    }
    /**
     * Number of service years based on hireYear
     * @return difference between CURRENT_YEAR and hireYear 
     */
    public int getServiceYears()
    {
        return CURRENT_YEAR - hireYear;
    }
    /**
     * setter for hireYear
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }
    /**
     * setter for idNum
     */
    public void setIDNum(String idNum)
    {
        this.idNum = idNum;
    }
    /**
     * getter for hireYear
     * 
     * @return year employee hired
     */
    public int getHireYear()
    {
        return hireYear;
    }
    /**
     * getters for idNum
     * 
     * @return employee's id number.
     */
    public String getIDNum()
    {
        return idNum;
    }
    /**
     * Overrides toString to print out Employee
     */
    @Override
    public String toString()
    {
        String output = super.toString() + "\nID Number: " + idNum + "\nYear Hired: " + hireYear +
         ", Years of Service: " + getServiceYears();
         return output;
    }
}