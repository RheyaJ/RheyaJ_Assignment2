import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Section extends Student{
    private char sec;
    Section(int id, String name,char sec){
        super(id,name);
        this.sec=sec;
    }

    public char getSec() {
        return sec;
    }

    public void setSec(char sec) {
        this.sec = sec;
    }

    public void display(){
        System.out.println("Id:"+getId());
        System.out.println("Name:"+super.getName());
        System.out.println("Final marks:"+fmarks);
        System.out.println("Section:"+getSec());
        super.displayMarks();
    }

    public static void main(String args[]){
        try {
            addMarks(10.0);

            Scanner sc=new Scanner(System.in);
            System.out.println("Enter id");
            int i=sc.nextInt();
            System.out.println("Enter name");
            String n=sc.next();
            System.out.println("Enter subject marks");
            double m=sc.nextDouble();


            BufferedReader buf = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Enter section");
            char s= (char) buf.read();

            // Object creation - new Section object allocated on HEAP
            Section section=new Section(i,n,s);

            //Method calls - each creates new stack frame
            section.callDefaultConstructor();
            section.addSubMarks(m);
            section.display();


        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

}
