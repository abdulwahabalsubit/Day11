public class Student extends Person {
    private int registerYear;


    public Student() {
    }

    public Student(String id, String name, int age, String email, String phoneNumber, int registerYear) {
        super(id, name, age, email, phoneNumber);
        this.registerYear = registerYear;

    }

    public int getRegisterYear() {
        return registerYear;
    }

    public void SetRegistreYear(int registerYear) {
        this.registerYear = registerYear;
    }
}
