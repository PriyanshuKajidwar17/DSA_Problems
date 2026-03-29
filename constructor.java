public class constructor {
    public static void main(String[] args)
    {
        Student s1 = new Student("Priyanshu");
        s1.display();
    }


}
class Student{
    String name;
    Student(String Studentname){
        name = Studentname;// instance variable....
        System.out.println("The constructor is called......");
    }

    void display()
    {
        System.out.println("Name : "+name);
    }
}
