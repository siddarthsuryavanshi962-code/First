import java.util.*;
import java.lang.*;
class P4 {
    public static void main(String[] args) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(10);
        ans.add(20);
        ans.add(30);
        ans.add(40);
        System.out.println(ans);
        //USING 
        for(var e : ans){
            System.out.println(e);

        }
        //iteraator
        Iterator itr = ans.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next() + " Using iterator");
        }
    }
    
}
