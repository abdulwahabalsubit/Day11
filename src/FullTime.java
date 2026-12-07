public class FullTime extends Teacher {
    private int bounce;

    public FullTime() {
    }

    public FullTime(String id, String name, int age, String email, String phoneNumber, int salary, String subject, int bounce) {
        super(id, name, age, email, phoneNumber, salary, subject);
        this.bounce = bounce;
    }

    public int getBounce() {
        return bounce;
    }

    public void setBounce(int bounce) {
        this.bounce = bounce;
    }

    public int calcuateSarlary() {
        return bounce + getSalary();
    }

}
