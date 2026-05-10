package Ss8_Bai1;

public class Main{
    public static void main(String[] args) {
        Student st1, st2;
        st1 = new Student(1, "Nguyen", 20);
        st2 = new Student(2, "Huy", 21);
        System.out.println("Id : " + st1.id + "Name : " + st1.name + "age : " + st1.age);
        System.out.println("Id : " + st2.id + "Name : " + st2.name + "age : " + st2.age);
    }
}
