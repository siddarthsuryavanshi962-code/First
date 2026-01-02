import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Plist {
    String Pname;
    String clg;
    int roll;
    Plist(String Pname,String clg,int roll){
        this.Pname = Pname;
        this.clg = clg;
        this.roll = roll;
    }
    void display(){
        System.out.println("Playern : " + Pname + " college" + clg + " Roll" + roll);
    }
}
class Client{
    public static void main(String[] args) {
        ArrayList<Object> ans = new ArrayList<>();
        ans.add(new Plist("Sahil", "tssm", 15));
        ans.add(new Plist("Sid", "tssm", 16));
        ans.add(new Plist("Shravni", "tssm", 17));
        ans.add(new Plist("Subh", "tssm", 18));
        Iterator itr  = ans.iterator();
        while(itr.hasNext()){
            Plist obj = (Plist)itr.next();
            obj.display();

        }
        System.out.println("j");
    } 
}
