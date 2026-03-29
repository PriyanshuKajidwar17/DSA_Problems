public class copyconstructor {
    private int rno;
    private String sname;

    public copyconstructor(int rno,String sname)
    {
        this.rno=rno;
        this.sname=sname;
    }
    public copyconstructor(copyconstructor x)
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
        copyconstructor s1 = new copyconstructor(1001,"Ebad");
        copyconstructor s2 = new copyconstructor(s1);

        s1.display();
        System.out.println("After copying");
        s2.display();
    }
    
}
