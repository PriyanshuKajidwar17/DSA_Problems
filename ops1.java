public class ops1 {
        public static void main(String[] args) {
        Student obj = new Student();
        obj.set_name("Priyanshu");
        obj.set_age(21);
        System.out.println(obj.name);
        System.out.println(obj.age);      
    }
}
class Student{
    String name;
    int age;
    
    Student()
    {
        int a=12;
        int b=20;
        int c= a+b;
        System.out.println("Sum of the two numbers : "+c);
    }


    void set_name(String newname){
        name = newname;
    }

    void set_age(int newage)
    {
        age = newage;
    }
}
