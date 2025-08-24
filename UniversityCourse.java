abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) throws Exception {
        if (credits <= 0) throw new Exception("Invalid credits");
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    public abstract int calculateWorkload();
}

class TheoryCourse extends Course {
    public TheoryCourse(String code, int credits) throws Exception {
        super(code, credits);
    }
    @Override
    public int calculateWorkload() { return getCredits() * 15; }
}

class LabCourse extends Course {
    public LabCourse(String code, int credits) throws Exception {
        super(code, credits);
    }
    @Override
    public int calculateWorkload() { return getCredits() * 10; }
}

public class UniversityCourse {
    public static void main(String[] args) {
        try {
            Course t = new TheoryCourse("CS101", 3);
            Course l = new LabCourse("CS102", 2);
            System.out.println(t.getCourseCode() + " workload: " + t.calculateWorkload());
            System.out.println(l.getCourseCode() + " workload: " + l.calculateWorkload());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
