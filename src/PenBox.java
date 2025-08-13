import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

class PenBox extends Pen {
    private  List<Pen> pens=new ArrayList<>();
    public void  addPen(Pen pen){
        int i=0;
        pens.add(pen);
        System.out.println("Pen object :"+pens.get(i++).getPenId()+"created");
    }
    public  void removePen(int index){
        if (index >= 0 && index < pens.size()) {
            if(pens.get(index).getPenId()==index)
                pens.remove(index);
        }
        System.out.println("Pen object:"+pens.get(index).getPenId()+"removed");
    }
    public void listAllPens(){
        for (int i = 0; i <pens.size(); i++) {
            System.out.println(pens.get(i).getPenId());
            pens.get(i).getPenDetails();
        }
    }
    public void findPenByColor(String color) {
        List<Pen> result = new ArrayList<>();
        for (Pen pen : pens) {
            if (pen.getPenColor().equalsIgnoreCase(color)) {
                result.add(pen);
            }
        }
        for(Pen pen:result){
            System.out.println("Pen with id: "+pen.getPenId()+"has the color: "+color);
        }
    }
    public static void main(String args[]){
        PenBox p=new PenBox();
       p.addPen(new Pen(0,"red","ballpoint"));
       p.addPen(new Pen(10,"blue","fountain"));
       p.addPen(new Pen(100,"blue","pump"));
       p.listAllPens();
       p.findPenByColor("blue");
       p.removePen(0);
    }
}
