//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person p1 = new Person();
    Person p2 = new Person();
    Person p3 = new Person();
    Person p4 = new Person("4000", "rawaf", 10, "rawaf@gmail.comf", "0553343343");
    Person p5 = new Person("5000", "abdulmalik", 60, "abdulmalik@gmail.comf", "0553365343");
    Person p6 = new Person("6000", "saeed", 40, "saeed#gmail.comf", "05538943");

    Teacher t1 = new Teacher("T0001", "ahmed", 35, "t1@teacher.dev", "0567890", 7000, "Java");
    Teacher t2 = new Teacher("T0002", "saad", 36, "t2@teacher.dev", "0567890", 7000, "Java");
    Teacher t3 = new Teacher("T0003", "yazeed", 37, "t3@teacher.dev", "0567890", 7000, "Java");

    FullTime tf1 = new FullTime("T0005", "F0005", 35, "t5@teacher.dev", "05555555", 8000, "ruby", 100);
    PartTime tp1 = new PartTime("T0005", "F0005", 35, "t@teacher.dev", "05555555", 8000, "PHP", 6);


    Student s1 = new Student("S0001", "student1", 20, "s1@student.dev", "056899438798", 1441);
    Student s2 = new Student("S0001", "student3", 21, "s2@student.dev", "056899438798", 1445);
    Student s3 = new Student("S0001", "student3", 22, "s3@student.dev", "056899438798", 1443);

    p1.setId("1000");
    p1.setName("abdulwahab");
    p1.setPhoneNumber("0507423930");
    p1.setAge(30);
    p1.setEmail("abdulwahabalsubit@smail.sa");

    p2.setId("2000");
    p2.setName("Naif");
    p2.setPhoneNumber("055555555555555");
    p2.setAge(25);
    p2.setEmail("naif@gmail.com");

    p3.setId("3000");
    p3.setName("wareef");
    p3.setPhoneNumber("0588349274");
    p3.setAge(18);
    p3.setEmail("wareef");


    System.out.println("========== info about  " + p1.getName() + " ===============");
    System.out.println("id: " + p1.getId());
    System.out.println("name: " + p1.getName());
    System.out.println("age: " + p1.getAge());
    System.out.println("phone number: " + p1.getPhoneNumber());
    System.out.println("email: " + p1.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p2.getName() + " ===============");
    System.out.println("id: " + p1.getId());
    System.out.println("name: " + p2.getName());
    System.out.println("age: " + p2.getAge());
    System.out.println("phone number: " + p2.getPhoneNumber());
    System.out.println("email: " + p2.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p3.getName() + " ===============");
    System.out.println("id: " + p1.getId());
    System.out.println("name: " + p3.getName());
    System.out.println("age: " + p3.getAge());
    System.out.println("phone number: " + p3.getPhoneNumber());
    System.out.println("email: " + p3.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p4.getName() + " ===============");
    System.out.println("id: " + p1.getId());
    System.out.println("name: " + p4.getName());
    System.out.println("age: " + p4.getAge());
    System.out.println("phone number: " + p4.getPhoneNumber());
    System.out.println("email: " + p4.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p5.getName() + " ===============");
    System.out.println("id: " + p5.getId());
    System.out.println("name: " + p5.getName());
    System.out.println("age: " + p5.getAge());
    System.out.println("phone number: " + p5.getPhoneNumber());
    System.out.println("email: " + p5.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p6.getName() + " ===============");
    System.out.println("id: " + p6.getId());
    System.out.println("name: " + p6.getName());
    System.out.println("age: " + p6.getAge());
    System.out.println("phone number: " + p6.getPhoneNumber());
    System.out.println("email: " + p6.getEmail());
    System.out.println("++++++++++++++++++++");

    System.out.println();
    System.out.println("-------------Teacher Details------------");
    System.out.println();

    System.out.println("========== info about teacher " + t1.getName() + " ===============");
    System.out.println("id: " + t1.getId());
    System.out.println("teacher name: " + t1.getName());
    System.out.println("age: " + t1.getAge());
    System.out.println("phone number: " + t1.getPhoneNumber());
    System.out.println("email: " + t1.getEmail());
    System.out.println("salary: " + t1.getSalary());
    System.out.println("subject: " + t1.getSubject());
    System.out.println("exprinceYear: " + t1.getExprinceYear());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about teacher " + t2.getName() + " ===============");
    System.out.println("id: " + t2.getId());
    System.out.println("teacher name: " + t2.getName());
    System.out.println("age: " + t2.getAge());
    System.out.println("phone number: " + t2.getPhoneNumber());
    System.out.println("email: " + t2.getEmail());
    System.out.println("salary: " + t2.getSalary());
    System.out.println("subject: " + t2.getSubject());
    System.out.println("exprinceYear: " + t2.getExprinceYear());
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about teacher " + t1.getName() + " ===============");
    System.out.println("id: " + t3.getId());
    System.out.println("teacher name: " + t3.getName());
    System.out.println("age: " + t3.getAge());
    System.out.println("phone number: " + t3.getPhoneNumber());
    System.out.println("email: " + t3.getEmail());
    System.out.println("salary: " + t3.getSalary());
    System.out.println("subject: " + t3.getSubject());
    System.out.println("exprinceYear: " + t3.getExprinceYear());
    System.out.println("++++++++++++++++++++");


    System.out.println();
    System.out.println("-------------Teacher Full Time Details------------");
    System.out.println();

    System.out.println("========== info about teacher " + tf1.getName() + " ===============");
    System.out.println("id: " + tf1.getId());
    System.out.println("teacher name: " + tf1.getName());
    System.out.println("age: " + tf1.getAge());
    System.out.println("phone number: " + tf1.getPhoneNumber());
    System.out.println("email: " + tf1.getEmail());
    System.out.println("salary: " + tf1.getSalary());
    System.out.println("subject: " + tf1.getSubject());
    System.out.println("bounce: " + tf1.calcuateSarlary());
    System.out.println("++++++++++++++++++++");

    System.out.println();
    System.out.println("-------------Teacher Part Time Details------------");
    System.out.println();

    System.out.println("========== info about teacher " + tp1.getName() + " ===============");
    System.out.println("id: " + tp1.getId());
    System.out.println("teacher name: " + tp1.getName());
    System.out.println("age: " + tp1.getAge());
    System.out.println("phone number: " + tp1.getPhoneNumber());
    System.out.println("email: " + tp1.getEmail());
    System.out.println("salary: " + tp1.getSalary());
    System.out.println("subject: " + tp1.getSubject());
    System.out.println("bounce: " + tp1.calcuateSarlary());
    System.out.println("++++++++++++++++++++");

}
