
/**
 * Program represents a person with a name.
 * 
 * @author Nicole Rodriguez
 * @version v1.0
 * @since 12/5/2026
 */
public class Person
{
    public static final int CURRENT_YEAR = 2026;
    private String name;
    /**
     * Default constructor that initializes the name to "No name yet"
     */
    public Person()
    {
        name= "No name yet";
    }
    /**
     * Constructor that initializes a person with a name.
     */
    public Person(String name)
    {
        this.name= name;
    }
    /**
     * Sets the persons's name.
     * 
     * @param name sets name of person
     */
    public void setName(String name)
    {
        this.name = name;
    }
    /**
     * Get the person's name.
     * 
     * @return the person's name.
     */
    public String getName()
    {
        return name; 
    }
    /**
     * Returns the person's information as a String.
     * 
     * @return the person's name
     */
    @Override
    public String toString()
    {
        String output = "Name: " + name;
        return name;
    }
   
}