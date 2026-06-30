import java.util.ArrayList;

public class GradeManager
{
    private ArrayList<Student> students;

    public GradeManager()
    {
        this.students = new ArrayList<>();
    }
    public boolean addStudent(String name)
    {
        if(findStudent(name) != null)
        {
            System.out.println("Name /" + name + "/ already exists");
            return false;
        }
        students.add(new Student(name));
        System.out.println("Name /" + name + "/ is added");
        return true;
    }
    public Student findStudent(String name)
    {
        for(Student s : students)
        {
            if(s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }
    public void addGradeToStudent(String name,double grade)
    {
        Student student =  findStudent(name);

        if(student == null)
        {
            System.out.println("  ✗  Student \"" + name + "\" not found.");
            return;
        }
        if (grade < 0 || grade > 100) {
            System.out.println("  ✗  Invalid grade. Please enter a value between 0 and 100.");
            return;
        }

        student.addGrade(grade);
        System.out.println("  ✓  Grade " + grade + " added to \"" + name + "\".");
    }

    public String getReportText() {
        if (students.isEmpty()) {
            return "No students to report.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=====================================\n");
        sb.append("        STUDENT GRADE REPORT\n");
        sb.append("=====================================\n\n");

        for (Student s : students) {
            sb.append("Student : ").append(s.getName()).append("\n");
            sb.append("Grades  : ").append(s.getGrades()).append("\n");
            sb.append(String.format("Average : %.2f%n", s.getAverage()));
            sb.append(String.format("Highest : %.2f%n", s.getHighest()));
            sb.append(String.format("Lowest  : %.2f%n", s.getLowest()));
            sb.append("-------------------------------------\n");
        }

        sb.append("\n        CLASS STATISTICS\n");
        sb.append("=====================================\n");
        sb.append(String.format("Class Average : %.2f%n", getClassAverage()));
        sb.append(String.format("Top Score     : %.2f%n", getClassHighest()));
        sb.append(String.format("Lowest Score  : %.2f%n", getClassLowest()));

        return sb.toString();
    }
    public void printReport()
    {
        if (students.isEmpty()) {
            System.out.println("\n  No students to report.");
            return;
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         STUDENT GRADE REPORT             ║");
        System.out.println("╠══════════════════════════════════════════╣");

        for (Student s : students) {
            System.out.println("║  Student : " + padRight(s.getName(), 30) + "║");
            System.out.println("║  Grades  : " + padRight(s.getGrades().toString(), 30) + "║");
            System.out.printf( "║  Average : %-30.2f║%n", s.getAverage());
            System.out.printf( "║  Highest : %-30.2f║%n", s.getHighest());
            System.out.printf( "║  Lowest  : %-30.2f║%n", s.getLowest());
            System.out.println("╠══════════════════════════════════════════╣");
        }

        // Overall class statistics
        System.out.println("║         CLASS STATISTICS                 ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf( "║  Class Average : %-24.2f║%n", getClassAverage());
        System.out.printf( "║  Top Score     : %-24.2f║%n", getClassHighest());
        System.out.printf( "║  Lowest Score  : %-24.2f║%n", getClassLowest());
        System.out.println("╚══════════════════════════════════════════╝");
    }
    private double getClassAverage()
    {
        if(students.isEmpty()) return 0.0;

        double total = 0.0;
        int count = 0;
        for(Student s: students)
        {
            for(double g : s.getGrades())
            {
                total += g;
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }
    private double getClassHighest()
    {
        double highest = Double.MIN_VALUE;
        for(Student s : students)
        {
            if(s.getHighest() > highest) highest = s.getHighest();
        }
        return highest == Double.MIN_VALUE ? 0.0 : highest;
    }
    private double getClassLowest()
    {
        double lowest = Double.MAX_VALUE;
        for (Student s : students) {
            if (s.getLowest() < lowest) lowest = s.getLowest();
        }
        return lowest == Double.MAX_VALUE ? 0.0 : lowest;
    }
    private String padRight(String text, int length)
    {
        if(text.length() > length) text = text.substring(0, length - 3) + "...";
        return String.format("%-" + length + "s", text);
    }
}