
public class class1 {
    public static void main(String[] args) {
        Student s1 = new Student();//Student()-- is a constructor suppose if we dont have 100 instance variables we will not write 100 times s1.1,s1,2 and so on. Hnece,this constructors comes in game

        Student s2=new Student(66,"RAM",99);//constructor with arguements is called

        System.out.println(s1.rno);
        System.out.println(s1.name);
        System.out.println(s1.marks);
        System.out.println(s2.rno);
        System.out.println(s2.name);
        System.out.println(s2.marks);

    }
}
class Student{
    int rno;
    String name;
    float marks;
    void changeName(String newName){
        name=newName;
    }
    void greeting(){
        System.out.println("HEY "+this.name);
    }
    Student(){       //making of constructor --- NO ARGUEMENTS
        this.rno=12;//using of this operator
        this.name="bhavya";
        this.marks=144;
    }
    Student(int rn,String n,float mark){//WITH ARGUEMNTS KNOWN AS--- CONSTRUCTOR OVERLOADING
        this.rno=rn;
        this.name=n;
        this.marks=mark;
    }
}