public class Person implements Institute {
    private String id;
    private String name;
    private String phoneNumber;
    private String nationalId;
    private int age;
    private String email;


    public Person() {
    }

    public Person(String id, String name, int age, String email, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        if (!email.contains("@")) {
            System.out.println("invalid email");
        } else {
            this.email = email;
        }

        if (phoneNumber.length() == 10 && phoneNumber.startsWith("0")) {
            this.phoneNumber = phoneNumber;
        } else
            System.out.println("the phone number less then or grater than 10 digit");
    }

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }


    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.length() == 10 && phoneNumber.startsWith("0")) {
            this.phoneNumber = phoneNumber;
        } else
            System.out.println("the phone number less then or grater than 10 digit");
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setAge(Integer age) {
        this.age = age;

    }

    public Integer getAge() {
        return age;
    }

    public void setEmail(String email) {
        if (!email.contains("@") && !email.contains(".")) {
            System.out.println("invalid email");
        } else
            this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void instaitueName() {
        System.out.println("Tuwaq");
    }

    @Override
    public void location() {
        System.out.println("Riyad");
    }

    @Override
    public void conntact() {
        System.out.println("056677788");
    }
}
