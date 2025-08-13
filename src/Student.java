public class Student{
    //INSTANCE VARIABLES (Object State - stored on HEAP)
    private int id;
    private String name;
    private double mm;
    private final String school="NPS";//// Instance scope + final - immutable after initialization
    //========================================================================
    // Class scope - shared among ALL Student objects
    public static double fmarks;
    //==========================================================================
    public Student(){

    }
    public Student(int id, String name){
        this.id=id;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public final void addSubMarks(double marks){
        mm=marks;
    }

    public void displayMarks() {
        System.out.println("Subject marks:"+mm);
    }

    public void callDefaultConstructor(){
        Student ob=new Student();
    }

    //static method-class scope
    public static void addMarks(double m){
        fmarks=m;
    }
}


