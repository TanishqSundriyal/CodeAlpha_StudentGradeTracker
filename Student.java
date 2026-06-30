import java.util.ArrayList;

public class Student
{
    private String name;
    private ArrayList<Double> grades;

    public Student(String name)
    {
        this.name = name;
        this.grades = new ArrayList<>();
    }
    public void addGrade(double grade)
    {
        grades.add(grade);
    }
    public double getAverage()
    {
        if (grades.isEmpty()) return 0.0;

        double total = 0.0;
        for(double g : grades)
        {
            total += g;
        }
        return total / grades.size();
    }
    public double getHighest()
    {
        if(grades.isEmpty()) return 0.0;

        double highest = grades.get(0);
        for(double g : grades)
        {
            if(g > highest) highest = g;
        }
        return highest;
    }
    public double getLowest()
    {
        if(grades.isEmpty()) return 0.0;

        double lowest = grades.get(0);
        for(double g : grades)
        {
            if(g < lowest) lowest = g;
        }
        return lowest;
    }
    public String getName()
    {
        return name;
    }
    public ArrayList<Double> getGrades()
    {
        return grades;
    }
}