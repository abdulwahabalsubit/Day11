public class PartTime extends Teacher {
    private int hours;

    public PartTime() {
    }

    public PartTime(String id, String name, int age, String email, String phoneNumber, int salary, String subject, int hours) {
        super(id, name, age, email, phoneNumber, salary, subject);
        this.hours = hours;
    }


    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public int getPartTime(int partTime) {

        return partTime;
    }
    public double calcuateSarlary()
    {
        return hours * 1.5;
    }
}
