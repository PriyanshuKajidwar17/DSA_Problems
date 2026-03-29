public class Studentcopy {
    private int rno;
    private String sname;

    Studentcopy(int rno,String sname)
    {
        this.rno=rno;
        this.sname=sname;
    }
    Studentcopy(Studentcopy x)
    {
        this.rno=x.rno;
        this.sname=x.sname;
    }
    public void display()
    {
        System.out.println("Roll Number: "+rno);
        System.out.println("Student Name: "+sname);
    }

    public static void main(String[] args)
    {
        Studentcopy s1 = new Studentcopy(1001,"Ebad");
        Studentcopy s2 = new Studentcopy(s1);

        s1.display();
        System.out.println("After copying");
        s2.display();
    }
    
}
