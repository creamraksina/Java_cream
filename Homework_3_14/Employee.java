package Homework_3_14;

public class Employee 
{
    private String firstname;
    private String lastname;
    private double mounthlysalary;

    // Constructor
    public Employee(String first, String last , double salary)
    {
        firstname = first;
        lastname  = last;
        if (salary >= 0.0 )
        {
            mounthlysalary = salary;
        }
    }

    public void setfirstname (String first)
    {
        firstname = first;
    }

    public String getfirstname()
    {
        return firstname;
    }

    public void setlastname(String last)
    {
        lastname = last;
    }

    public String getlastname()
    {
        return lastname;
    }

    public void setmounthlysalary(double salary)
    {
        if(salary >= 0.0)
            mounthlysalary = salary;
    }

    public double getmounthlysalary()
    {
        return mounthlysalary;
    }
}
