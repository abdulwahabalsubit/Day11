public class Teacher extends Person {
    private int salary;
    private String subject;
    private int exprinceYear;


    public Teacher(){}
    public Teacher(String id, String name, int age, String email, String phoneNumber, int salary, String subject) {
        super(id, name, age, email, phoneNumber);
        this.salary = salary;
        this.subject = subject;
    }

    public Teacher(String id, String name) {
        super(id, name);
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getExprinceYear() {
        return exprinceYear;
    }

    public void setExprinceYear(int exprinceYear) {
        this.exprinceYear = exprinceYear;
    }

    @Override
    public String toString() {
//        super.toString();
        return "[Subject]: " + subject;
    }


}
