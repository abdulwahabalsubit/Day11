//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person p1 = new Person();
    Person p2 = new Person();
    Person p3 = new Person();
    Person p4 = new Person("4000", "rawaf", 10, "rawaf@gmail.comf", "0553343343");
    Person p5 = new Person("5000", "abdulmalik", 60, "abdulmalik@gmail.comf", "0553365343");
    Person p6 = new Person("6000", "saeed", 40, "saeed#gmail.comf", "05538943");

//    System.out.println("abdw@test.ss".lastIndexOf("."));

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


/*
    p1.id = "1000";
    p1.name = "abdulwahab";
    p1.phoneNumber = "0507423930";
    p1.age = 30;
    p1.email = "abdulwahabalsubit@smail.sa";


    p2.id = "2000";
    p2.name = "Naif";
    p2.phoneNumber = "055555555555555";
    p2.age = 25;
    p2.email = "naif@gmail.com";

    p3.id = "3000";
    p3.name = "wareef";
    p3.phoneNumber = "0588349274";
    p3.age = 18;
    p3.email = "wareef";


    System.out.println("========== info about  " + p1.name + " ===============");
    System.out.println("id: " + p1.id);
    System.out.println("name: " + p1.name);
    System.out.println("age: " + p1.age);
    System.out.println("phone number: " + p1.phoneNumber);
    System.out.println("email: " + p1.email);
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p2.name + " ===============");
    System.out.println("id: " + p1.id);
    System.out.println("name: " + p2.name);
    System.out.println("age: " + p2.age);
    System.out.println("phone number: " + p2.phoneNumber);
    System.out.println("email: " + p2.email);
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p3.name + " ===============");
    System.out.println("id: " + p1.id);
    System.out.println("name: " + p3.name);
    System.out.println("age: " + p3.age);
    System.out.println("phone number: " + p3.phoneNumber);
    System.out.println("email: " + p3.email);
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p4.name + " ===============");
    System.out.println("id: " + p1.id);
    System.out.println("name: " + p4.name);
    System.out.println("age: " + p4.age);
    System.out.println("phone number: " + p4.phoneNumber);
    System.out.println("email: " + p4.email);
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p5.name + " ===============");
    System.out.println("id: " + p5.id);
    System.out.println("name: " + p5.name);
    System.out.println("age: " + p5.age);
    System.out.println("phone number: " + p5.phoneNumber);
    System.out.println("email: " + p5.email);
    System.out.println("++++++++++++++++++++");

    System.out.println("========== info about person " + p6.name + " ===============");
    System.out.println("id: " + p6.id);
    System.out.println("name: " + p6.name);
    System.out.println("age: " + p6.age);
    System.out.println("phone number: " + p6.phoneNumber);
    System.out.println("email: " + p6.email);
    System.out.println("++++++++++++++++++++");
*/


}
